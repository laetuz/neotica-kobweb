# Neotica Website

[Neotica](https://neotica.id/) is a software development studio specializing in mobile applications and libraries.

Our mission is to explore new frontiers in software development, crafting high-quality applications for users and powerful tools for fellow developers.

For business inquiries or consultations on your Android and iOS project, please contact us via email.

This website is built using [Kotlin](https://kotlinlang.org/), [Kobweb](https://github.com/varabyte/kobweb), and [Compose for Web](https://compose-web.ui.jetbrains.org/).

## Documentation

- `docs/DESIGN.md` — the retro design system
- `docs/public-endpoints.md` — public API guide
- `docs/knowledge.md` — project journal / working notes
- `docs/ss/` — timestamped visual screen previews captured per UI commit
- `AGENTS.md` — commands, routes, and conventions

## Running the Project

This project uses [Gradle](https://gradle.org/) as its build tool. To run the development server, use the following command:

```bash
./gradlew :site:jsBrowserDevelopmentRun
```

This will start a local server, and you can view the website in your browser, typically at `http://localhost:8080`.

## Project Structure

- `site/src/jsMain/kotlin`: Contains the Kotlin source code for the website, built with Kobweb and Compose for Web.
  - `id/neotica/neotica/pages`: Defines the different pages of the website.
  - `id/neotica/neotica/components`: Contains reusable UI components.
  - `id/neotica/neotica/AppEntry.kt`: The main entry point for the Kobweb application.
- `site/src/jsMain/resources`: Contains static resources like images and fonts.
- `docs/`: Repository documentation and visual screen snapshots (`docs/ss/`). Kept outside `:site` so it is ignored by Kobweb builds and static exports.
- `build.gradle.kts` and `settings.gradle.kts`: Gradle build configuration files.

## Deploying the Project

To deploy the website, you need to generate the static files. You can do this using the following Gradle command:

```bash
./gradlew :site:kobwebExport
```

This command will build the project and output the static files to the `site/.kobweb/site/` directory (`pages/`, `resources/`, `system/`). You can then deploy these files to any static web hosting service.