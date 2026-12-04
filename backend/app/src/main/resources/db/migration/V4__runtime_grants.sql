-- Privilégios do papel de runtime (`sociera_app`) — ADR-007.
--
-- Executado pelo `sociera_migrator` (dono dos schemas/tabelas). O runtime recebe apenas
-- DML (SELECT/INSERT/UPDATE/DELETE) + uso de sequences; nenhum privilégio de DDL.
--
-- `ON ALL TABLES/SEQUENCES` cobre o que já existe; `ALTER DEFAULT PRIVILEGES` cobre o que
-- o migrator criar no futuro. Por isso migrations novas devem rodar sempre como migrator.

DO $$
DECLARE
  schema_name text;
BEGIN
  FOREACH schema_name IN ARRAY ARRAY[
    'common', 'iam', 'parties', 'pipeline', 'activities', 'audit', 'automation'
  ]
  LOOP
    EXECUTE format('GRANT USAGE ON SCHEMA %I TO sociera_app', schema_name);

    EXECUTE format(
      'GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA %I TO sociera_app',
      schema_name
    );
    EXECUTE format(
      'GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA %I TO sociera_app',
      schema_name
    );

    EXECUTE format(
      'ALTER DEFAULT PRIVILEGES FOR ROLE sociera_migrator IN SCHEMA %I '
      'GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO sociera_app',
      schema_name
    );
    EXECUTE format(
      'ALTER DEFAULT PRIVILEGES FOR ROLE sociera_migrator IN SCHEMA %I '
      'GRANT USAGE, SELECT ON SEQUENCES TO sociera_app',
      schema_name
    );
  END LOOP;
END $$;

-- `quarkus.flyway.validate-at-start=true` (somente leitura): o runtime precisa enxergar o
-- histórico do Flyway, que vive no schema `public`. Não há DML/DDL sobre essa tabela.
GRANT USAGE ON SCHEMA public TO sociera_app;
GRANT SELECT ON TABLE public.flyway_schema_history TO sociera_app;
