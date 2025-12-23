package com.wisal.android.compose.nav3.app.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.serialization.NavKeySerializer
import androidx.savedstate.compose.serialization.serializers.MutableStateSerializer

private const val TAG = "NavigationState"

/**
 * A composable function that creates and remembers a [NavigationState] instance.
 * This state is preserved across configuration changes.
 * @param startRoute The initial navigation key to be displayed.
 * @param topLevelRoutes A set of navigation keys that represent the top-level destinations (e.g., in a bottom bar).
 * @return A remembered instance of [NavigationState].
 */
@Composable
fun rememberNavigationState(
    startRoute: NavKey,
    topLevelRoutes: Set<NavKey>
) : NavigationState {

    // Remembers the current top-level route and saves it across process death.
    val topLevelRoute = rememberSerializable(
        startRoute, topLevelRoutes,
        serializer = MutableStateSerializer(NavKeySerializer())
    ) {
        mutableStateOf(startRoute)
    }

    // Creates and remembers a map of back stacks, one for each top-level route.
    val backStacks = topLevelRoutes.associateWith { key -> rememberNavBackStack(key) }

    // Remembers the final NavigationState object.
    return remember(startRoute,topLevelRoute) {
        NavigationState(
            startRoute = startRoute,
            topLevelRoute = topLevelRoute,
            backStacks = backStacks
        )
    }
}


/**
 * A state holder class that manages the navigation state, including the current top-level route
 * and the back stacks for each top-level destination.
 * @param startRoute The initial top-level route.
 * @param topLevelRoute A mutable state holding the currently selected top-level route.
 * @param backStacks A map associating each top-level route key with its navigation back stack.
 */
class NavigationState (
    val startRoute: NavKey,
    topLevelRoute: MutableState<NavKey>,
    val backStacks: Map<NavKey, NavBackStack<NavKey>>
) {
    // Allows direct getting and setting of the top-level route key.
    var topLevelRoute: NavKey by topLevelRoute

    // Determines which back stacks are currently active and should be displayed.
    val stacksInUse: List<NavKey>
        get() = if (startRoute == topLevelRoute) {
            listOf<NavKey>(startRoute)
        } else {
            listOf(startRoute,topLevelRoute)
        }
}


/**
 * An extension function that converts the navigation state into a displayable list of [NavEntry]s.
 * It applies necessary decorators for state saving (SaveableStateHolder) and ViewModel management.
 * @param entryProvider A lambda that provides the actual Composable content ([NavEntry]) for a given [NavKey].
 * @return A snapshot state list of the navigation entries to be displayed.
 */
@Composable
fun NavigationState.toEntries(
    entryProvider: (NavKey) -> NavEntry<NavKey>
): SnapshotStateList<NavEntry<NavKey>> {
    // Decorates entries for each back stack to handle ViewModels and saved state.
    val decoratedEntries = backStacks.mapValues { (_, stack) ->
        val decorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator<NavKey>(),
            rememberViewModelStoreNavEntryDecorator()
        )
        rememberDecoratedNavEntries(
            backStack = stack,
            entryDecorators = decorators,
            entryProvider = entryProvider
        )
    }
    // Flattens the active back stacks into a single list for the NavDisplay to render.
    val stackInUse = stacksInUse
        .flatMap { decoratedEntries[it] ?: emptyList() }
        .toMutableStateList()
    return stackInUse
}