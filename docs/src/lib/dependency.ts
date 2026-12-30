// The dependency on the library, with the version these docs were built from. Used by DependencySnippet.astro and by
// the Markdown copies of the pages (markdown.ts).
export const version: string = import.meta.env.LIBRARY_VERSION;

export const maven = (artifact: string) => `<dependency>
    <groupId>io.github.wimdeblauwe</groupId>
    <artifactId>${artifact}</artifactId>
    <version>${version}</version>
</dependency>`;

export const gradle = (artifact: string) => `implementation 'io.github.wimdeblauwe:${artifact}:${version}'`;
