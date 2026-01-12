# Repository Guidelines

## Project Structure & Module Organization

This repository is a multi-module Spring Boot backend + Vue 3 admin UI:

- `admin-server/`: Spring Boot application entrypoint (`cn.admin.boot.server.AdminServerApplication`)
- `admin-module-system/`, `admin-module-infra/`: business modules (APIs, services, persistence)
- `admin-framework/`: shared framework code and custom starters (web/security/mybatis/redis/etc.)
- `admin-dependencies/`: Maven BOM / dependency version management
- `admin-vue3/`: Vue 3 + Vite + Element Plus frontend (has its own scoped `admin-vue3/AGENTS.md`)
- `sql/`: database initialization and vendor-specific scripts
- `script/`: deployment/ops scripts

## Build, Test, and Development Commands

Backend (Maven, JDK 21):

- `mvn -pl admin-server -am clean package`: build backend (and required modules)
- `mvn -pl admin-server -am test`: run backend unit tests (JUnit 5 via Surefire)
- `mvn -pl admin-server spring-boot:run`: run backend from Maven (uses `local` profile by default)
- Run from IDE: launch `cn.admin.boot.server.AdminServerApplication`

Frontend (Node + pnpm recommended):

- `cd admin-vue3 && pnpm i`: install dependencies (preferred; keeps `pnpm-lock.yaml` authoritative)
- `cd admin-vue3 && pnpm dev`: start Vite dev server
- `cd admin-vue3 && pnpm build:prod`: production build

## Coding Style & Naming Conventions

- Java: follow existing Spring Boot conventions; keep packages under `cn.admin.boot.*`; use 4-space indentation.
- Lombok is enabled (see `lombok.config`); prefer chain-style accessors and consistent `equals/hashCode`.
- Frontend formatting/linting lives in `admin-vue3/` (`prettier.config.js`, `.eslintrc.js`, `stylelint.config.js`).

## Testing Guidelines

- Backend tests go under `*/src/test/java` and should be named `*Test` (JUnit 5).
- If you touch core logic, add/extend tests; if no tests exist for the area, prefer narrow unit tests over large integration tests.
- Frontend currently has no dedicated test script; run `cd admin-vue3 && pnpm ts:check` plus lint commands before PRs.

## Commit & Pull Request Guidelines

- Git history is not available in this workspace, so existing commit conventions can’t be derived; use Conventional Commits (e.g., `feat(infra): add file storage provider`).
- PRs: include a short summary, steps to verify, screenshots for UI changes, and note any `sql/` migrations or `application-*.yaml` config changes.

## Security & Configuration Tips

- Do not commit real credentials or internal hostnames; keep local-only values in `admin-server/src/main/resources/application-local.yaml` or environment variables.
