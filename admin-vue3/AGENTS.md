# Repository Guidelines

## Project Structure

- `src/`: application code (Vue 3 + TypeScript)
  - `src/main.ts`: app bootstrap (plugins, store, router)
  - `src/router/`: route definitions and guards
  - `src/store/`: Pinia stores
  - `src/api/`: API clients and request types
  - `src/views/`: page-level views (feature modules)
  - `src/components/`: shared/reusable components
  - `src/layout/`: layout shell and navigation
  - `src/styles/`: global SCSS (see `src/styles/index.scss`)
  - `src/locales/`: i18n resources
  - `src/assets/`: bundled static assets
- `public/`: static files copied as-is at build time
- `build/vite/`: Vite plugin and dependency optimization setup
- `types/`: global `.d.ts` (referenced by `tsconfig.json`)

## Build, Test, and Development Commands

- `pnpm i`: install dependencies (Node `>=16`, pnpm `>=8.6`)
- Use `pnpm` for installs; keep `pnpm-lock.yaml` updated (avoid generating `package-lock.json`).
- `pnpm dev`: start local dev server using `--mode env.local`
- `pnpm dev-server`: start dev server using `--mode dev`
- `pnpm ts:check`: type-check via `vue-tsc` (no emit)
- `pnpm lint:eslint`: run ESLint with auto-fix for `src/**`
- `pnpm lint:format`: format with Prettier (targeting `src/**/*`)
- `pnpm lint:style`: run Stylelint with auto-fix for Vue/SCSS/CSS
- `pnpm build:prod` (or `build:dev|build:test|build:stage`): Vite build for a specific mode
- `pnpm preview` / `pnpm serve:prod`: preview the built output locally

## Configuration & Environment

- Env files live at repo root (e.g. `.env.local`, `.env.dev`, `.env.test`, `.env.prod`); Vite loads them by `--mode` in `vite.config.ts`.
- Common variables: `VITE_BASE_URL`, `VITE_PORT`, `VITE_BASE_PATH`, `VITE_OUT_DIR`.
- SCSS shared variables are injected automatically via `@use "@/styles/variables.scss" as *;` (see `vite.config.ts`).

## Coding Style & Naming Conventions

- Indentation: 2 spaces; max line length: ~100 (`.editorconfig`, `prettier.config.js`).
- Prettier: single quotes, no semicolons (`semi: false`).
- Prefer path alias `@/…` for imports (`vite.config.ts`, `tsconfig.json`).
- Vue components: use `PascalCase` file/component names; keep page views under `src/views/`.

## Testing Guidelines

- This repo does not define a dedicated unit/e2e test command in `package.json` today.
- Minimum safety checks before PRs: `pnpm ts:check` + lint commands above.

## Commit & Pull Request Guidelines

- Git history is not available in this workspace, so conventions can’t be derived here; use Conventional Commits (common with `@commitlint/*`): e.g. `feat(router): add dynamic routes`.
- PRs: include a short summary, screenshots/GIFs for UI changes, and note any `.env*`/config updates or breaking changes.
