// The sidebar, and with it the order of the pages in llms.txt (src/lib/markdown.ts). Every page must be listed here:
// scripts/check.mjs fails on one that is not.
export const sidebar = [
  {label: 'Start here', items: ['index', 'getting-started']},
  {
    label: 'Controllers',
    items: [
      'controllers/mapping-requests',
      'controllers/request-headers',
      'controllers/response-headers',
      'controllers/html-fragments',
      'controllers/exceptions',
    ],
  },
  {label: 'Spring Security', items: ['security/overview', 'security/expired-session', 'security/signing-in']},
  {label: 'Thymeleaf', items: ['thymeleaf/dialect', 'thymeleaf/markup-selectors', 'thymeleaf/csrf']},
  {label: 'Reference', items: ['reference/json-mapper']},
];
