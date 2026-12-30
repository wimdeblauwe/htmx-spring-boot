// The llms.txt index (https://llmstxt.org): every page with its description, linking the Markdown copies, plus
// llms-full.txt with the whole docs.
import type {APIRoute} from 'astro';
import {version} from '../lib/dependency';
import {markdownUrl, sections, siteRoot} from '../lib/markdown';

export const GET: APIRoute = async () => {
  const lists = (await sections()).map(section => `## ${section.title}\n\n` + section.entries
      .map(entry => `- [${entry.data.title}](${markdownUrl(entry)})${entry.data.description ? ': ' + entry.data.description : ''}`)
      .join('\n'));
  const text = `# htmx-spring-boot

> Spring Boot library for htmx: annotations, controller method arguments and views for the htmx request and response
> headers, htmx-friendly Spring Security handlers, and a Thymeleaf dialect for the htmx attributes. Works with Spring MVC.

These docs describe version ${version}, for htmx 4. The docs of other versions live next to this one, at /<version>/.
Version 5.x is for htmx 2: its docs are the README.md of the 5.x branch on GitHub.

Use \`htmx-spring-boot-thymeleaf\` in a project with Thymeleaf templates, and \`htmx-spring-boot\` in any other project.
Adding the dependency is enough to activate the library.

${lists.join('\n\n')}

## Optional

- [All docs in one file](${new URL('llms-full.txt', siteRoot()).href}): every page above, in this order.
`;
  return new Response(text, {headers: {'Content-Type': 'text/plain; charset=utf-8'}});
};
