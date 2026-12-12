<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# external-java-format-intellij-plugin Changelog

## [Unreleased] - 2025-02-01

- support Java 25
- upgrade java-formatter to configurable-java-format-2026.21.1-all-deps.jar
- migrate the persisted formatter jar of older plugin versions to the newly bundled jar
- remove outdated formatter jars from the plugin bundle
- use the native --max-line-length flag instead of --width in default arguments

## [1.0.12] - 2025-06-10

- Fix minor issues in code quality

## [1.0.11] - 2025-06-10

- upgrade Idea

## [1.0.10] - 2025-02-01

## [1.0.9] - 2025-02-01

- upgrade Idea
- upgrade java-formatter to configurable-google-java-format-2025.21.2-all-deps.jar

## [1.0.6] - 2024-09-19

- upgrade Idea and Gradle

## [1.0.4] - 2024-04-21

- fix build workflow
- upgrade included formatter to version 2024.21.1

## [1.0.1] - 2024-04-05

- implement test-button for preview and verify configuration
- implement the use of Standard-In for formatter instead of filename
- optimize Icon

## [0.0.12] - 2024-02-25

- preparation for marketplace

## [0.0.11] - 2024-02-23

- Support Java 21

## [0.0.10] - 2023-12-11

- Support Intellij 2023.3

## [0.0.9] - 2023-08-14

- Support Intellij 2023.2

## [0.0.8] - 2023-04-03

- Remove Until-Version

## [0.0.7] - 2022-12-22

- Refactoring.

## [0.0.6] - 2022-12-20

### Added

- Fix Unsaved-Documents-Bug.

## [0.0.5] - 2022-12-19

### Added

- Fix Unsaved-Documents-Bug.

## [0.0.4] - 2022-12-18

### Added

- Remove prior call to platform formatter.

## [0.0.3] - 2022-12-16

### Added

- Call platform formatter prior formatting service.

## [0.0.2] - 2022-12-13

### Added

## [0.0.1] - 2022-12-08

### Added

- Initial scaffold created
  from [IntelliJ Platform Plugin Template](https://github.com/JetBrains/intellij-platform-plugin-template)
- Set default formatter to the 120 characters line length using configurable-google-java-format
  from (configurable-google-java-format)[https://github.com/MrDolch/configurable-google-java-format]