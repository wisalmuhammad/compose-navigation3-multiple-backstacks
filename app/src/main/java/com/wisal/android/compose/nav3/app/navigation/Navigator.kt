package com.wisal.android.compose.nav3.app.navigation

import android.util.Log
import androidx.navigation3.runtime.NavKey
import kotlin.text.get

private const val TAG = "Navigator"
/**
 * A class responsible for handling navigation actions within the app.
 * It uses a [NavigationState] object to manipulate the navigation back stacks.
 * @param state The [NavigationState] that this navigator will control.
 */
class Navigator(val state: NavigationState){

    /**
     * Navigates to the given route.
     * If the route is a top-level destination, it switches the current top-level tab.
     * Otherwise, it pushes the new route onto the current back stack.
     * @param route The [NavKey] of the destination.
     */
    fun navigate(route: NavKey){
        // Check if the destination is a top-level route (e.g., a screen in the bottom nav bar).
        if (route in state.backStacks.keys){
            // If it is a top-level route, simply switch the active top-level destination.
            state.topLevelRoute = route
        } else {
            // Otherwise, add the new route to the back stack of the currently active top-level destination.
            state.backStacks[state.topLevelRoute]?.add(route)
        }
    }

    /**
     * Handles the back navigation action.
     * If the current back stack has more than one entry, it pops the last one.
     * If it's at the root of a non-start top-level destination, it navigates back to the start destination's stack.
     */
    fun goBack(){
        // Get the back stack for the currently selected top-level route.
        val currentStack = state.backStacks[state.topLevelRoute] ?:
        // Throw an error if the back stack doesn't exist, which should not happen in a valid state.
        error("Stack for ${state.topLevelRoute} not found")

        // If the back stack is not empty, check if we are at the root of this stack.
        if (currentStack.size > 1){
            // If there are more items in the stack, simply pop the last one to go back.
            currentStack.removeLastOrNull()
        } else if (state.topLevelRoute != state.startRoute) {
            // If we are at the root of a non-start top-level destination, switch back to the start route.
            state.topLevelRoute = state.startRoute
        }
    }
}