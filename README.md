# Textile Management Commons

Shared request/response DTOs and API enums used by the backend and desktop UI.

Maven coordinates: `com.aarudh:textile-management-commons:0.4.0`.

This version adds `Access` contracts for sessions, permissions, roles and users, and `Workflow.TemplateName` for PO creation. Install it before building the matching backend and desktop client.

## Local development

```bash
mvn clean install
```

This installs the artifact only in your local Maven repository.

## Publishing

The `Publish Maven package` GitHub Actions workflow publishes this artifact to GitHub Packages when a `v*` tag is pushed. The tag must match the version in `pom.xml`; for this release:

```bash
git tag v0.4.0
git push origin v0.4.0
```

The workflow uses `GITHUB_TOKEN`; no package token should be committed to this repository.

## Consuming the package

The backend and factory desktop client use this package. Configure Maven credentials in `~/.m2/settings.xml` with a server id of `github` and a GitHub personal access token (classic) with `read:packages`. Keep the token outside the repository. Grant the consuming repositories read access to the package in GitHub's package settings.

See GitHub's [Apache Maven registry documentation](https://docs.github.com/en/packages/working-with-a-github-packages-registry/working-with-the-apache-maven-registry) for authentication and access details.
