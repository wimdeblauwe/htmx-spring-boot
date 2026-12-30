// The docs as Markdown, for coding agents: every page at <page>.md and the llms.txt files at the site's root
// (see src/pages/). Built from the MDX source, not from the rendered HTML.
import {getCollection, type CollectionEntry} from 'astro:content';
import {sidebar} from '../sidebar.mjs';
import {gradle, maven, version} from './dependency';

export type DocsEntry = CollectionEntry<'docs'>;

export type Section = { title: string; entries: DocsEntry[] };

/** The docs in the sidebar's order. */
export async function sections(): Promise<Section[]> {
  const entries = await getCollection('docs');
  return sidebar.map(section => ({
    title: section.label,
    entries: section.items
        .map(id => entries.find(entry => entry.id === id))
        .filter((entry): entry is DocsEntry => entry !== undefined),
  }));
}

/**
 * The site's root as an absolute URL, with a trailing slash: .../htmx-spring-boot/current/ when published,
 * http://localhost:4321/ for a local build (astro.config.mjs).
 */
export function siteRoot(): URL {
  const base = import.meta.env.BASE_URL.replace(/\/?$/, '/');
  return new URL(base, import.meta.env.SITE);
}

/** The HTML page of an entry, e.g. .../thymeleaf/dialect/ (the root page for "index"). */
export function pageUrl(entry: DocsEntry): string {
  return new URL(!entry.id || entry.id === 'index' ? '' : entry.id + '/', siteRoot()).href;
}

/** The Markdown copy of an entry, e.g. .../thymeleaf/dialect.md (.../index.md for the root page). */
export function markdownUrl(entry: { id: string }): string {
  // Starlight's route data has the root page's id as '', the collection as 'index'.
  return new URL((entry.id || 'index') + '.md', siteRoot()).href;
}

/** The whole page as Markdown: title, description, the page's URL, then the body. */
export function pageMarkdown(entry: DocsEntry): string {
  const description = entry.data.description ? `\n> ${entry.data.description}\n` : '';
  return `# ${entry.data.title}\n${description}\nSource: ${pageUrl(entry)}\n\n${bodyMarkdown(entry).trim()}\n`;
}

/** Several pages as one Markdown file, for llms-full.txt. */
export function pagesMarkdown(title: string, summary: string, entries: DocsEntry[]): string {
  return `# ${title}\n\n> ${summary}\n\nVersion ${version}.\n\n`
      + entries.map(entry => demoteHeadings(pageMarkdown(entry))).join('\n---\n\n');
}

/** One level deeper for every heading outside code blocks, so a page's title sits under the file's. */
function demoteHeadings(markdown: string): string {
  let fence: string | null = null;
  return markdown.split('\n').map(line => {
    const fenceMatch = line.match(/^\s*(`{3,}|~{3,})/);
    if (fence) {
      if (fenceMatch && fenceMatch[1].startsWith(fence)) {
        fence = null;
      }
      return line;
    }
    if (fenceMatch) {
      fence = fenceMatch[1];
      return line;
    }
    return line.replace(/^(#{1,5}) /, '#$1 ');
  }).join('\n');
}

/**
 * The MDX body with everything that is not Markdown replaced: imports dropped, DependencySnippet written out,
 * Starlight's asides as block quotes, and links to other pages pointed at their Markdown copies. Code blocks are left
 * alone.
 */
export function bodyMarkdown(entry: DocsEntry): string {
  const out: string[] = [];
  let fence: string | null = null;
  let aside = false;
  const push = (line: string) => out.push(aside ? (line ? '> ' + line : '>') : line);
  for (const line of (entry.body ?? '').split('\n')) {
    const fenceMatch = line.match(/^\s*(`{3,}|~{3,})/);
    if (fence) {
      // A code block in an aside stays inside its block quote, to its closing fence.
      push(line);
      if (fenceMatch && fenceMatch[1].startsWith(fence)) {
        fence = null;
      }
      continue;
    }
    if (fenceMatch) {
      fence = fenceMatch[1];
      push(line.replace(/^(\s*(?:`{3,}|~{3,})\w*).*$/, '$1'));
      continue;
    }
    if (/^import\s.+from\s+['"].+['"];?\s*$/.test(line)) {
      continue;
    }
    const asideStart = line.match(/^:::(note|tip|caution|danger)(?:\[(.*)\])?\s*$/);
    if (asideStart) {
      const kind = asideStart[1][0].toUpperCase() + asideStart[1].slice(1);
      out.push(`> **${kind}${asideStart[2] ? ': ' + asideStart[2] : ''}**`, '>');
      aside = true;
      continue;
    }
    if (aside && line.trim() === ':::') {
      aside = false;
      continue;
    }
    const dependency = line.match(/^\s*<DependencySnippet\s+artifact="([^"]+)"\s*\/>\s*$/);
    if (dependency) {
      const artifact = dependency[1];
      out.push(`Maven:\n\n\`\`\`xml\n${maven(artifact)}\n\`\`\`\n\nGradle:\n\n\`\`\`groovy\n${gradle(artifact)}\n\`\`\``);
      continue;
    }
    push(rewriteLinks(line, entry));
  }
  return out.join('\n').replace(/\n{3,}/g, '\n\n');
}

/** Relative links to other docs pages, e.g. ](../dialect/#custom-attributes), become absolute links to their Markdown copies. */
function rewriteLinks(line: string, entry: DocsEntry): string {
  const page = new URL(pageUrl(entry));
  return line.replace(/\]\((\.{1,2}\/[^)\s]*)\)/g, (match, link: string) => {
    const target = new URL(link, page);
    if (!target.href.startsWith(siteRoot().href)) {
      return match;
    }
    const path = target.pathname.slice(siteRoot().pathname.length).replace(/\/$/, '');
    return `](${new URL((path || 'index') + '.md', siteRoot()).href}${target.hash})`;
  });
}
