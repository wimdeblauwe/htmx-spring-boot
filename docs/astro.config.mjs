// @ts-check
import {defineConfig} from 'astro/config';
import starlight from '@astrojs/starlight';
import {readFileSync} from 'node:fs';
import {sidebar} from './src/sidebar.mjs';

// The docs are published into per-version directories of the gh-pages branch (/current/, /6.2.0/), served by GitHub
// Pages under https://wimdeblauwe.github.io/htmx-spring-boot/. So `base` is that whole path, set through DOCS_BASE
// (e.g. /htmx-spring-boot/current). Local dev and preview use /.
// Every internal link must be relative or go through import.meta.env.BASE_URL, never start with a hard-coded "/".
const site = process.env.DOCS_BASE ? 'https://wimdeblauwe.github.io' : 'http://localhost:4321';
const base = process.env.DOCS_BASE ?? '/';

// The library's version, shown in the dependency snippets: the first <version> after the parent project's artifactId.
const pom = readFileSync(new URL('../pom.xml', import.meta.url), 'utf8');
const version = pom.match(/<artifactId>htmx-spring-boot-parent<\/artifactId>\s*<version>([^<]+)<\/version>/)?.[1];
if (!version) {
  throw new Error('Could not read the version of htmx-spring-boot-parent from ../pom.xml');
}

export default defineConfig({
  site,
  base,
  vite: {define: {'import.meta.env.LIBRARY_VERSION': JSON.stringify(version)}},
  integrations: [
    starlight({
      title: 'htmx-spring-boot',
      description: 'Spring Boot and Thymeleaf library for htmx.',
      customCss: ['./src/styles/docs.css'],
      // Links each page's Markdown copy (src/pages/[...slug].md.ts), so an agent that fetched the HTML finds it.
      routeMiddleware: './src/routeData.ts',
      social: [{icon: 'github', label: 'GitHub', href: 'https://github.com/wimdeblauwe/htmx-spring-boot'}],
      editLink: {baseUrl: 'https://github.com/wimdeblauwe/htmx-spring-boot/edit/main/docs/'},
      sidebar,
    }),
  ],
});
