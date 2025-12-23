# Jetpack Navigation 3 with Multiple Backstacks and Complex UI

This project is a practical demonstration of advanced navigation patterns using Jetpack Navigation 3 in a Jetpack Compose application. It showcases how to implement a robust navigation structure featuring multiple backstacks, a bottom navigation bar, and a modal navigation drawer.

The core concept is to treat items in both the bottom bar and the navigation drawer as top-level destinations. Each top-level destination maintains its own independent navigation stack, preserving its state even when the user switches to another top-level screen. This provides a seamless and intuitive user experience, which is a common requirement in modern Android applications.

## Key Features Implemented

*   **Multiple Backstacks**: The app manages a separate backstack for each top-level navigation item. This means users can navigate deep into one section (e.g., Home -> Home Details), switch to another section (e.g., Profile), and then return to the Home section to find their navigation state perfectly preserved.
*   **Bottom Navigation Bar**: Implements a standard `NavigationBar` for primary, top-level destinations (Home, Favorites, Profile).
*   **Modal Navigation Drawer**: A `ModalNavigationDrawer` is used for secondary or less frequently accessed top-level destinations (Settings, About).
*   **State Preservation**: The entire navigation state, including which tab is selected and the backstack for each tab, is saved and restored across configuration changes (like screen rotation) and process death.
*   **Type-Safe Navigation**: Navigation is handled in a type-safe manner using Kotlin `sealed interface` and `@Serializable` objects for navigation keys (`AppKey`), which reduces runtime errors.
*   **Centralized Navigation Logic**: A `Navigator` class centralizes navigation actions (`navigate`, `goBack`), while a `NavigationState` class holds the overall state, promoting a clean and maintainable architecture.
*   **Custom Animations**: The project demonstrates how to apply custom enter and exit transitions for navigation between screens.
*   **Dependency Injection**: Uses Hilt for managing dependencies.

## Project Structure and Key Components

The navigation logic is organized into several key files within the `com.wisal.android.compose.nav3.app.navigation` package.

### `NavigationState.kt`

This is the core state holder for our navigation system.
*   **`rememberNavigationState()`**: A composable function that creates and remembers the `NavigationState`. It initializes the backstacks for each top-level route and preserves the currently selected top-level route across configuration changes.
*   **`NavigationState` class**: This class holds the `startRoute`, the currently selected `topLevelRoute`, and a map of all backstacks.
*   **`toEntries()` extension function**: A crucial function that converts the current navigation state into a list of `NavEntry` objects that can be rendered by `NavDisplay`. It also applies decorators for ViewModel and `SavedStateHandle` support.

### `Navigator.kt`

This class provides simple, imperative APIs to perform navigation actions.
*   **`navigate(route: NavKey)`**: If the `route` is a top-level destination, it switches the active `topLevelRoute`. Otherwise, it pushes the `route` onto the current backstack.
*   **`goBack()`**: It intelligently handles back navigation. It pops the current screen from the stack if possible. If the user is at the root of a non-start top-level screen, it navigates them back to the starting top-level screen.

### `MyApp.kt`

This is the main Composable that wires everything together.
*   It initializes `rememberNavigationState` and the `Navigator`.
*   It sets up the `ModalNavigationDrawer`, which contains the `Scaffold`.
*   The `Scaffold` includes the `TopAppBar`, `NavigationBar`, and the main content area.
*   The `TopAppBar` dynamically shows either a back arrow or a menu icon depending on whether the current screen is a top-level destination.
*   The `NavigationBar` is only shown for primary top-level screens.
*   **`NavDisplay`**: This is the container from the Navigation 3 library that displays the composable for the current route and handles the animations between screen transitions.

## How It Works: The Navigation Flow

1.  **Initialization**: `MyApp` sets up the `NavigationState` with `AppKey.Home` as the starting route and defines all top-level destinations (from both the bottom bar and the drawer).

2.  **Display**: The `NavDisplay` composable gets a list of entries to display from the `navigationState.toEntries()` function. It renders the last entry in the list, which represents the top of the navigation stack.

3.  **Navigation**:
    *   When a user clicks a bottom bar or drawer item, `navigator.navigate(key)` is called.
    *   The `Navigator` checks if the key is a top-level destination. If yes, it updates the `topLevelRoute` in the `NavigationState`.
    *   This state change causes `MyApp` to recompose. `navigationState.toEntries()` now provides the backstack for the *new* top-level route to `NavDisplay`.
    *   If the destination is not a top-level one (e.g., navigating from `Home` to `Home1`), the `Navigator` simply pushes the new key onto the current backstack. This also triggers a recomposition and `NavDisplay` shows the new screen.

4.  **Going Back**:
    *   When the user presses the back button (system or in-app), `navigator.goBack()` is called.
    *   The `Navigator` pops the current screen from the active backstack.
    *   If the stack is empty and the user is not on the starting tab, it switches them back to the starting tab.

## How to Use

1.  **Clone the repository.**
2.  **Open the project** in a recent version of Android Studio.
3.  **Run the `app` module** on an emulator or a physical device.

Explore the code in the files mentioned above to see the implementation details. You can easily extend this pattern by:
*   Adding new top-level destinations to `bottomTopLevelNavItems` or `drawerTopLevelNavItems` in `MyApp.kt`.
*   Adding new nested screens within a feature file (e.g., adding a new screen in `Home.kt`).
*   Defining new `NavKey` objects in the sealed interface `AppKey`.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
