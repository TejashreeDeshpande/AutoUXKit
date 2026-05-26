# AutoUXKit

AutoUXKit is an Android project designed for automotive user interfaces. It provides a set of Jetpack Compose components and screens tailored for vehicle displays.

## Project Structure

- **`:autouxsdk`**: A library containing reusable UI components (Buttons, Cards, Tiles, etc.) and design tokens.
- **`:app`**: A sample application demonstrating the use of the SDK with various screens like System UI, Dialer, and Media.
- **`tools/figma_token_importer`**: A tool to import design tokens from Figma.

## Features

- Custom Theme supporting different Vehicle UX Modes (e.g., Parked) and Display Types (e.g., Center).
- Standardized UI components for consistency.
- Figma integration for design-to-code workflow.

## Getting Started

1. Open the project in Android Studio.
2. Sync the project with Gradle files.
3. Run the `:app` module on an automotive emulator for better results.
