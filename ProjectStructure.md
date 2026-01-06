# Project Structure: Mood & Roast Analyzer

The application will be refactored into modular components for better organization and maintainability.

## File List

1. **`MoodRoastApp.java`** (Main Class)
   - Effectively the "Main Page" / Dashboard.
   - Contains the `JFrame` and manages navigation (using `CardLayout`).
   - Displays the Welcome Screen with buttons to choose between features.

2. **`MoodDetectorPanel.java`**
   - A dedicated `JPanel` class for the **Mood Detector** feature.
   - Contains all specific UI components (RadioButtons, TextFields) and logic for mood analysis.
   - Includes a "Back" button to return to the Main Menu.

3. **`RoastGeneratorPanel.java`**
   - A dedicated `JPanel` class for the **Friend Roast Generator** feature.
   - Contains all specific UI components (ComboBox, TextFields) and logic for roast generation.
   - Includes a "Back" button to return to the Main Menu.

## Navigation Flow
`[ Main Menu ]` <---> `[ Mood Detector Panel ]`
      ^
      |
      v
`[ Roast Generator Panel ]`
