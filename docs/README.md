# Documentation site

The documentation site: [Astro](https://astro.build) with [Starlight](https://starlight.astro.build). A standalone pnpm
project, not part of the Maven build. The pages are in `src/content/docs/`.

## Commands

```shell
pnpm install
pnpm run dev       # http://localhost:4321
pnpm run build     # into dist/
pnpm run check     # links, headings and Markdown copies of the built site
```

## Things to know

- **Links** between pages are relative (`../dialect/#custom-attributes`), because every version of the site is served
  from its own directory. `DOCS_BASE` sets that directory for a build, e.g.
  `DOCS_BASE=/htmx-spring-boot/current pnpm run build`; pass the same value to `pnpm run check`.
- **The version** in the dependency snippets (`<DependencySnippet artifact="htmx-spring-boot"/>`) comes from the root
  `pom.xml`.
- **A new page** goes into `src/sidebar.mjs`, which also orders `llms.txt`.
- **For coding agents**, every page is also published as Markdown (`thymeleaf/dialect.md`), indexed by `llms.txt`
  and collected in `llms-full.txt`.

## Publishing

GitHub Pages serves the site from the `gh-pages` branch, written by `.github/workflows/publish-docs.yml`:

| Path | What |
|---|---|
| `/<version>/` | The docs of every release and release candidate, and the SNAPSHOT of every push to `main` |
| `/current/` | The newest final release |
| `/` | Redirects to `/current/` |

It runs from the Build workflow on `main`, from the Release workflow, and by hand with a `ref` to rebuild the docs of a
tag. Versions that are not on the site have their docs in the `README.md` of their tag.
