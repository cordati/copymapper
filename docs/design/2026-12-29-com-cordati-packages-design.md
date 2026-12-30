# Change the base package to com.cordati (design)

Date: 2026-12-29
Status: approved.
Base package: `com.cordati.copymapper` (before this change: `pt.dazz.copymapper`)
Parent spec: `2026-11-10-copymapper-design.md`

## 1. Intent

The GitHub organization `dazz-pt` changed its name to `cordati`, and the projects use the domain `cordati.com`.
This change applies the new name to the Maven group, the Java packages, the Gradle plugin id, and the addresses.
The library has no known users, so one release changes all the names.

## 2. Names

| Item | Before | After |
|---|---|---|
| Maven group | `pt.dazz.copymapper` | `com.cordati.copymapper` |
| Java packages | `pt.dazz.copymapper.*` | `com.cordati.copymapper.*` |
| Gradle plugin id | `pt.dazz.copymapper.copybook` | `com.cordati.copymapper.copybook` |
| Repository address | `github.com/dazz-pt/copymapper` | `github.com/cordati/copymapper` |

The module names, the types, the annotations, the configuration keys, and the behavior do not change.

## 3. Non-goals

- No relocation POMs in the group `pt.dazz.copymapper`. The published versions stay on Maven Central.
- No change to the design `2026-11-16-copymapper-rename-design.md`. It is the record of the rename in `0.28.0`.

## 4. Constraints

- The rules of `ArchitectureTest` and the PIT `targetClasses` must use the new packages. A rule with the old package passes with nothing to check.
- An attestation keeps the repository name at the time of the release. The command for `0.28.0` must use `dazz-pt/copymapper`. A test on 2026-12-29 showed that the command with `cordati/copymapper` fails for this release.
- The release is `0.29.0`. Do not write `BREAKING CHANGE` in a commit message: the release would become `1.0.0`.

## 5. Before the release

**CAUTION:** Do not start the release workflow before the namespace `com.cordati` shows **Verified** on Maven Central. The publication fails without it.

1. Add the namespace `com.cordati` in <https://central.sonatype.com>.
2. Add the DNS `TXT` record with the verification key to the domain `cordati.com`.
3. Make sure that the account of the token in the environment `maven-central` owns the namespace.

The README files show the version `0.28.0` with the new group until the release workflow sets the new version.
Version `0.28.0` does not exist in the new group.

## 6. The check at the end

A search for `dazz` without case finds only these items:

- This design document and `2026-11-16-copymapper-rename-design.md`.
- The migration page `docs/wiki/Migrate-to-CopyMapper.md`.
- The section "Verify an artifact" of the README.
- The sentences in `RELEASING.md` that give the old groups.
