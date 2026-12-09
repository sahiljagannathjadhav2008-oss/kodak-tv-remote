// Modified by Sahil Jadhav (2026) for "Kodak TV Remote": removed Support/About and Donation routes.
// Original work: Copyright Hari Moradiya, licensed under the Apache License 2.0 (see LICENSE).

package com.hari.androidtvremote.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")
    data object Main : Screen("main")
    data object Remote : Screen("remote")
    data object Cast : Screen("cast")
    data object Discovery : Screen("discovery")
    data object Settings : Screen("settings")
    data object RemoteControls : Screen("remote_controls")
    data object Appearance : Screen("appearance")
    data object CastPlayer : Screen("cast_player")
    data object ManageShortcuts : Screen("manage_shortcuts")
    data object QuickLaunchOrder : Screen("quick_launch_order")
    data object CustomizeLayout : Screen("customize_layout")
}
