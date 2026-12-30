[![Discord](https://img.shields.io/discord/725789699527933952)](https://four.htmx.org/discord)
[![Maven Central](https://maven-badges.sml.io/sonatype-central/io.github.wimdeblauwe/htmx-spring-boot/badge.svg)](https://maven-badges.sml.io/sonatype-central/io.github.wimdeblauwe/htmx-spring-boot)
[![javadoc](https://javadoc.io/badge2/io.github.wimdeblauwe/htmx-spring-boot/javadoc.svg)](https://javadoc.io/doc/io.github.wimdeblauwe/htmx-spring-boot)

# Spring Boot and Thymeleaf library for htmx 4.x and later

> 📕 Want to write production-ready Spring Boot starters like this one? Read [Crafting Spring Boot Starters](https://www.wimdeblauwe.com/books/crafting-spring-boot-starters/).

The project simplifies the integration of [htmx](https://four.htmx.org/) with [Spring Boot](https://spring.io/projects/spring-boot) / [Spring Web MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html) applications.
It provides a set of views, annotations, and argument resolvers for controllers to easily handle htmx-related request and response headers.
This ensures seamless interaction between the frontend and backend, especially for dynamic content updates via htmx.

Additionally, the project includes a custom [Thymeleaf](https://www.thymeleaf.org/) dialect to enable smooth rendering of htmx-specific attributes within Thymeleaf templates.
With these tools, developers can quickly implement htmx-driven interactions, such as AJAX-based partial page updates, with minimal configuration.

> ℹ️ For htmx 2.x support, please refer to the [5.x branch](https://github.com/wimdeblauwe/htmx-spring-boot/tree/5.x).

## Documentation

See https://wimdeblauwe.github.io/htmx-spring-boot/ for the documentation.
[Getting started](https://wimdeblauwe.github.io/htmx-spring-boot/current/getting-started/) shows how to add the library to your project.

The sources of the documentation are in [docs](docs/README.md).

## Compatibility

| Library version                                                                       | htmx     | Spring Boot  | Minimum Java version | Documentation                                                                          |
|---------------------------------------------------------------------------------------|----------|--------------|----------------------|----------------------------------------------------------------------------------------|
| [6.1.1](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/6.1.1)           | 4.x      | 4.2.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/6.1.1/README.md)      |
| [6.0.3](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/6.0.3)           | 4.x      | 4.1.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/6.0.3/README.md)      |
| [5.2.0](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/5.2.0)           | 1.x, 2.x | 4.0.8        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/5.2.0/README.md)      |
| [5.1.1](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/5.1.1)           | 1.x, 2.x | 4.0.8        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/5.1.1/README.md)      |
| [5.1.0](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/5.0.0)           | 1.x, 2.x | 4.0.3        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/5.1.0/README.md)      |
| [5.0.0](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/5.0.0)           | 1.x, 2.x | 4.0.0        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/5.0.0/README.md)      |
| [4.0.3](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/4.0.3)           | 1.x, 2.x | 3.4.x, 3.5.x | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/4.0.3/README.md)      |
| [3.6.2](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/3.6.2)           | 1.x, 2.x | 3.2.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/3.6.2/README.md)      |
| [3.5.1](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/3.5.1)           | 1.x, 2.x | 3.2.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/3.5.1/README.md)      |
| [3.4.1](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/3.4.1)           | 1.x, 2.x | 3.2.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/3.4.1/README.md)      |
| [3.3.0](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/3.3.0)           | 1.x      | 3.1.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/3.3.0/README.md)      |
| [3.2.0](https://github.com/wimdeblauwe/htmx-spring-boot/releases/tag/3.2.0)           | 1.x      | 3.1.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/3.2.0/README.md)      |
| [2.2.0](https://github.com/wimdeblauwe/htmx-spring-boot-thymeleaf/releases/tag/2.2.0) | 1.x      | 3.0.x        | 17                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/2.2.0/README.md)      |
| [1.0.0](https://github.com/wimdeblauwe/htmx-spring-boot-thymeleaf/releases/tag/1.0.0) | 1.x      | 2.7.x        | 11                   | [README.md](https://github.com/wimdeblauwe/htmx-spring-boot/blob/1.0.0/README.md)      |

## Contributing

Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

Please make sure to update tests as appropriate.

## Release

To release a new version of the project, follow these steps:

1. Update the `pom.xml` with the new release version.\
   `mvn versions:set -DgenerateBackupPoms=false -DnewVersion=<VERSION>`
2. Update Spring Boot compatibility in the `README.md`.
3. Commit the changes locally with the following commit message: `Release <VERSION>`.
4. Create a tag for the commit with the version (e.g. `1.0.0`) and push the tag.
5. Create a [new release](https://github.com/wimdeblauwe/htmx-spring-boot/releases/new) in GitHub. 
    - Select the newly pushed tag
    - Update the release notes.
    - This should automatically start the [release action](https://github.com/wimdeblauwe/htmx-spring-boot/actions).
6. Update `pom.xml` again with the next `SNAPSHOT` version.
7. Close the [milestone](https://github.com/wimdeblauwe/htmx-spring-boot/milestones) in GitHub.

## License

[Apache 2.0](https://choosealicense.com/licenses/apache-2.0/)
