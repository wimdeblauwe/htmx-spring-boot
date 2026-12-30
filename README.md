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

Commit messages follow [Conventional Commits](https://www.conventionalcommits.org/); the release notes are generated from them by [JReleaser](https://jreleaser.org).

To write the notes of a version by hand, add `src/jreleaser/templates/changelog-<version>.tpl`, such as `changelog-7.0.0.tpl`.
The release workflow then uses that file for the version and its release candidates.
The draft of the next release always has the generated notes.

### Draft of the next release

Every build of `main` publishes the docs of the development version (e.g. `/6.2.0-SNAPSHOT/`) and updates a draft release with the name of that version on the GitHub releases page.
Its notes list every commit since the last release, i.e. what the next release would contain.
Only people with write access can see the draft, and watchers of the repository don't get an email for it.
Nothing is published to Maven Central.
Don't publish the draft: delete it once its version has been released.

### A release

Run the [Release workflow](https://github.com/wimdeblauwe/htmx-spring-boot/actions/workflows/release.yml) on `main`, with the release version (e.g. `6.2.0`) and the next development version (e.g. `6.3.0-SNAPSHOT`).
It:

1. sets the release version, commits `chore(release): 6.2.0` and tags the commit `6.2.0`
2. builds and tests the library and the docs, then pushes the commit and the tag together
3. deploys to Maven Central and waits until the version is published
4. creates the GitHub release with the generated notes, and closes the milestone named `6.2.0` if there is one
5. publishes the docs to `/6.2.0/`, and to `/current/` if it is the newest final release
6. sets the next development version, commits it and runs the Build workflow

After a final release, add a row to the [compatibility](#compatibility) table, with a link to its docs: `https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0/`.

The workflow uses the repository secrets `OSSRH_USERNAME` and `OSSRH_PASSWORD` (a [Central Portal](https://central.sonatype.com) user token), `GPG_PRIVATE_KEY` (ASCII-armored: `gpg --armor --export-secret-keys <key id>`) and `GPG_PASSPHRASE`.
It pushes to the branch with the `GITHUB_TOKEN`, so a branch protection rule must let GitHub Actions push.

### A release candidate

A release candidate of the next major version is made from its own branch, so `main` can still get fixes for the current version.
Run the same workflow on that branch (e.g. `7.x`), with the release version `7.0.0-rc.1` and the next development version `7.0.0-SNAPSHOT`.
The workflow refuses a final release on such a branch.

- On GitHub, it is a pre-release. The last final release keeps the "Latest" label.
- The docs go to `/7.0.0-rc.1/`. `/current/` stays on the last final release.
- The generated notes list every commit since the previous release or release candidate. The notes of the final release start from the previous final release.
- It counts for the [monthly publishing limits](https://central.sonatype.org/publish/maven-central-publishing-limits/) of Maven Central.

Before the final release, merge the branch into `main` with a merge commit: `git merge --no-ff 7.x`.
Don't squash, because the release notes come from the separate commits.

### When a release fails halfway

**Before the push (build, tests or docs failed).**
Nothing left the runner.
Fix the problem and run the workflow again.

**After the push, before Maven Central (the deploy failed).**
The commit and the tag are on the branch of the release.
When the cause is outside this repository, such as the [monthly publishing limits](https://central.sonatype.org/publish/maven-central-publishing-limits/), solve it there.
Then use "Re-run failed jobs" on the failed run, within 30 days.
It deploys the same tag and continues with the remaining steps.
Don't push to that branch in the meantime.

When the code has to change, first check on the [Central Portal](https://central.sonatype.com/publishing/deployments) that the version was not published after all.
If it was not, delete the tag, revert the version commit on that branch and run the workflow again:

```shell
git push origin :refs/tags/6.2.0
git revert <version commit> && git push origin main
```

**After Maven Central (the GitHub release, the docs or the next version failed).**
The version is published and cannot be published again.
Use "Re-run failed jobs" here too, or finish the remaining steps by hand:

```shell
# The GitHub release, from the tag
git fetch --tags && git checkout 6.2.0
JRELEASER_GITHUB_TOKEN=<token> ./mvnw -B -N jreleaser:release -Drelease.skip-tag=true -Drelease.previous-tag=6.1.1
# Add -Drelease.changelog-template=src/jreleaser/templates/changelog-<version>.tpl if the version has its own notes

# The docs: run the "Publish docs" workflow on main with the tag as ref

# The next development version
git checkout main && git pull
.github/scripts/set-version.sh 6.3.0-SNAPSHOT
git commit -am "chore(release): prepare for next development iteration 6.3.0-SNAPSHOT" && git push
```

### Older versions

The branches of older versions, such as `5.x` and `6.0.x`, have their own process: publishing a GitHub release on a tag of that branch deploys it to Maven Central.
See the `README.md` of the branch.

## License

[Apache 2.0](https://choosealicense.com/licenses/apache-2.0/)
