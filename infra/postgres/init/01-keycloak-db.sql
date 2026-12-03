-- Banco dedicado do Keycloak — separado do banco da aplicação (`sociera`).
-- Evita que as tabelas do Keycloak ocupem o schema `public` e conflitem com o Flyway.
CREATE DATABASE keycloak;
