// Checks the built site (dist/), after `pnpm run build` with the same DOCS_BASE:
//
//   - every internal link and asset exists, and so does the heading a link points at
//   - llms.txt lists every page's Markdown copy, so every page is in the sidebar too
//   - no MDX is left in the Markdown copies

import {existsSync, readdirSync, readFileSync, statSync} from 'node:fs';
import {join, relative, sep} from 'node:path';

const dist = join(import.meta.dirname, '..', 'dist');
const base = (process.env.DOCS_BASE ?? '').replace(/\/?$/, '/');
const origin = 'https://docs.invalid';
const errors = [];

if (!existsSync(dist)) {
  console.error('[check] no dist/: run `pnpm run build` first');
  process.exit(1);
}

const files = readdirSync(dist, {recursive: true}).map(String).map(file => file.split(sep).join('/'));
const pages = files.filter(file => file.endsWith('.html') && file !== '404.html');
const html = new Map(pages.map(file => [file, readFileSync(join(dist, file), 'utf8')]));
const ids = new Map([...html].map(([file, text]) => [file, new Set([...text.matchAll(/\sid="([^"]+)"/g)].map(match => match[1]))]));

/** Why a URL of this site is broken, or null when it is fine. */
function problem(url) {
  if (!url.pathname.startsWith(base)) {
    return `is outside the base ${base}`;
  }
  let file = decodeURIComponent(url.pathname.slice(base.length));
  if (file === '' || file.endsWith('/')) {
    file += 'index.html';
  }
  const path = join(dist, file);
  if (!existsSync(path) || !statSync(path).isFile()) {
    return 'does not exist';
  }
  const hash = decodeURIComponent(url.hash.slice(1));
  return hash && ids.has(file) && !ids.get(file).has(hash) ? `has no #${hash}` : null;
}

for (const [file, text] of html) {
  const page = new URL(base + file.replace(/index\.html$/, ''), origin);
  for (const [, link] of text.matchAll(/\s(?:href|src)="([^"]+)"/g)) {
    const url = new URL(link.replaceAll('&amp;', '&'), page);
    const reason = url.origin === origin ? problem(url) : null;
    if (reason) {
      errors.push(`${file}: ${link} ${reason}`);
    }
  }
}

const listed = new Set([...readFileSync(join(dist, 'llms.txt'), 'utf8').matchAll(/\]\(([^)]+\.md)\)/g)]
    .map(match => new URL(match[1]).pathname.slice(base.length)));
const copies = files.filter(file => file.endsWith('.md'));
for (const copy of copies) {
  if (!listed.has(copy)) {
    errors.push(`llms.txt: ${copy} is not listed; add the page to src/sidebar.mjs`);
  }
  const prose = readFileSync(join(dist, copy), 'utf8').replace(/^(?:> )?\s*(`{3,})[^\n]*\n[\s\S]*?^(?:> )?\s*\1`*$/gm, '');
  const leftover = prose.match(/^(?:import\s|:::|\s*<\/?[A-Z]).*$/m);
  if (leftover) {
    errors.push(`${copy}: MDX left in the Markdown copy: ${leftover[0]}`);
  }
}

if (pages.length === 0 || copies.length !== pages.length) {
  errors.push(`${relative(process.cwd(), dist) || 'dist'}: ${pages.length} pages but ${copies.length} Markdown copies`);
}
if (errors.length > 0) {
  errors.forEach(error => console.error(`  ✗ ${error}`));
  console.error(`[check] ${errors.length} problem(s)`);
  process.exit(1);
}
console.log(`[check] ${pages.length} pages, their links and the Markdown copies are fine`);
