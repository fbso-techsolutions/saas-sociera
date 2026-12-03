import js from '@eslint/js';
import globals from 'globals';
import reactHooks from 'eslint-plugin-react-hooks';
import reactRefresh from 'eslint-plugin-react-refresh';
import prettierConfig from 'eslint-config-prettier/flat';
import tseslint from 'typescript-eslint';
import { defineConfig, globalIgnores } from 'eslint/config';

// Flat config (ESLint 10). Sem `.eslintrc`/`extends` de config legada.
// Alinhada ao padrão da org:
// https://github.com/fbso-techsolutions/platform-standards/blob/main/standards/engineering/coding-standards-react.md
export default defineConfig([
  // Build, artefatos gerados e dependências.
  globalIgnores(['dist', 'build', 'coverage']),

  // Aplicação (browser): React + TypeScript + hooks.
  {
    files: ['src/**/*.{ts,tsx}'],
    extends: [
      js.configs.recommended,
      tseslint.configs.recommended,
      reactHooks.configs.flat.recommended,
      reactRefresh.configs.vite,
    ],
    languageOptions: {
      globals: globals.browser,
    },
  },

  // Arquivos de tooling na raiz (Node).
  {
    files: ['*.config.{js,ts}', 'eslint.config.js'],
    extends: [js.configs.recommended, ...tseslint.configs.recommended],
    languageOptions: {
      globals: globals.node,
    },
  },

  // Desliga regras de formatação que conflitam com o Prettier (sempre por último).
  prettierConfig,
]);
