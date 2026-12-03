# Third-Party Notices

This file identifies third-party tools and services referenced by the Tizchin
repository. It is not a grant of rights to those third-party materials.

## Project material covered by this repository's MIT License

Subject to the exclusions below, the MIT License in the root `LICENSE` file is
intended to cover the original project material in this repository, including:

- the Tizchin application source code (HTML, CSS, JavaScript and Java);
- the project-specific Android XML resources and launcher artwork;
- the Persian project documentation, including `README.md` and `PROMPT_FA.md`;
- other original project-specific text and assets stored in this repository.

The copyright notice names ATA Nova Apps based on the repository owner's
confirmation that the necessary rights to publish and license these materials
are held or authorized.

## Third-party tools and services — excluded from this project's MIT grant

The following are referenced for building or hosting the project. They are
not relicensed by the Tizchin MIT License; each remains subject to its own
license, terms and notices:

| Component | Reference in this repository | Treatment |
|---|---|---|
| Android Gradle Plugin | `com.android.application` version `8.7.3` in `build.gradle` | Build tool; excluded |
| Gradle | Version `8.9` configured in the GitHub Actions workflow and documented in `README.md` | Build tool; excluded |
| Eclipse Temurin / OpenJDK | Java 17 selected by the workflow | Build runtime; excluded |
| GitHub Actions checkout | `actions/checkout@v4` | Hosted action; excluded |
| GitHub Actions setup-java | `actions/setup-java@v4` | Hosted action; excluded |
| Gradle setup action | `gradle/actions/setup-gradle@v4` | Hosted action; excluded |
| GitHub Actions upload-artifact | `actions/upload-artifact@v4` | Hosted action; excluded |
| Android SDK / Build Tools | Required by the Android build environment | External platform tools; excluded |

The current application module's Gradle file does not declare additional
application-library dependencies. This is a repository-level inspection, not
a complete software bill of materials (SBOM) for every transitive component
downloaded by Gradle, the Android SDK, or the hosted build environment.

## Assets, fonts, and other externally sourced material

At the time of this review, no separately downloaded third-party image, font
file, JavaScript library, CSS framework, CDN resource, or other vendored
third-party application asset was identified in the inspected project files.
The interface uses system font fallbacks. This finding does not establish the
provenance or legal ownership of every element solely from source inspection.

If any third-party code, artwork, font, sound, dataset, or other material is
added later, its exact source and license must be recorded here (or in a
separate notice file), and the material must be excluded from the project's
MIT grant unless its license expressly permits the intended redistribution
and sublicensing. Preserve any required attribution and license text.

## Names and trademarks

The MIT License grants rights in the covered copyrightable project material.
It does not grant permission to use the ATA Nova Apps name or logo, the
Tizchin name or logo, or any other trademark or brand identifier to imply
endorsement, affiliation, or official status. Any such use requires separate
permission from the relevant rights holder.

## Scope and review status

This notice records a limited inspection of the repository's source and build
configuration. It is not a legal opinion, does not verify chain of title, and
does not replace a dependency/license scan or review of the rights of any
contributors. Before distributing a release APK, review the licenses and
notices of all components actually packaged into that APK, including
transitive dependencies and platform components.
