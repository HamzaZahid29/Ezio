package com.hyperion.ezio.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Samsung Galaxy Dark Color Scheme
val SamsungDarkColorScheme = darkColorScheme(
    // Primary colors
    primary = SamsungBlue,                    // Primary Samsung blue
    secondary = SamsungLightBlue,             // Lighter accent
    tertiary = SamsungDarkBlue,                // Dark mode primary

    // Background and surface
    background = SamsungBackground,            // Dark background (#111418)
    surface = SamsungSurface,                  // Card/surface color (#1D242B)

    // Text colors
    onPrimary = SamsungTextPrimary,            // White text on primary buttons
    onSecondary = SamsungTextPrimary,          // White text on secondary buttons
    onBackground = SamsungTextPrimary,         // Primary text on background
    onSurface = SamsungTextPrimary,            // Primary text on surfaces

    // Variant text and icons
    onSurfaceVariant = SamsungTextSecondary,    // Secondary text/icons

    // Container colors (for cards, chips, etc.)
    primaryContainer = SamsungBlue.copy(alpha = 0.2f),
    secondaryContainer = SamsungLightBlue.copy(alpha = 0.2f),

    // Error colors (keeping standard Material error colors)
    error = Color(0xFFCF6679),
    errorContainer = Color(0xFFB00020).copy(alpha = 0.2f),

    // Other UI elements
    inversePrimary = SamsungLightBlue,
    inverseSurface = SamsungTextSecondary,
    surfaceTint = SamsungBlue,
    outline = SamsungTextSecondary.copy(alpha = 0.5f)
)


@Composable
fun EzioTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SamsungDarkColorScheme,
        typography = PoppinsTypography,
        content = content
    )
}