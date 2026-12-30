// Adds <link rel="alternate" type="text/markdown"> to every docs page, pointing at its Markdown copy.
import {getEntry} from 'astro:content';
import {defineRouteMiddleware} from '@astrojs/starlight/route-data';
import {markdownUrl} from './lib/markdown';

export const onRequest = defineRouteMiddleware(async context => {
  const route = context.locals.starlightRoute;
  // The 404 page is no docs entry and has no Markdown copy.
  if (!(await getEntry('docs', route.entry.id || 'index'))) {
    return;
  }
  route.head.push({tag: 'link', attrs: {rel: 'alternate', type: 'text/markdown', href: markdownUrl(route.entry)}});
});
