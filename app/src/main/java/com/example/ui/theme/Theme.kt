package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
  primary = NaturalSagePrimary,
  onPrimary = Color.White,
  primaryContainer = NaturalMintAccent,
  onPrimaryContainer = OnNaturalMintContainer,
  secondary = NaturalSageDark,
  onSecondary = Color.White,
  secondaryContainer = NaturalMintContainer,
  onSecondaryContainer = OnNaturalMintContainer,
  tertiary = NaturalSagePrimary,
  onTertiary = Color.White,
  tertiaryContainer = NaturalSageLight,
  onTertiaryContainer = OnNaturalMintContainer,
  background = WarmBackgroundLight,
  onBackground = OnSurfaceTextDark,
  surface = SurfaceCardLight,
  onSurface = OnSurfaceTextDark,
  surfaceVariant = NaturalMintContainer,
  onSurfaceVariant = OnSurfaceVariantMuted,
  outline = NaturalMintAccent.copy(alpha = 0.5f),
  outlineVariant = Color(0xFFE2E8F0),
  error = DangerSoftRed,
  errorContainer = DangerContainer,
  onErrorContainer = Color(0xFF991B1B)
)

private val DarkColorScheme = darkColorScheme(
  primary = NaturalMintAccent,
  onPrimary = OnNaturalMintContainer,
  primaryContainer = Color(0xFF2D4D41),
  onPrimaryContainer = NaturalMintContainer,
  secondary = NaturalSageLight,
  onSecondary = OnNaturalMintContainer,
  secondaryContainer = Color(0xFF253731),
  onSecondaryContainer = NaturalMintAccent,
  tertiary = NaturalMintAccent,
  onTertiary = OnNaturalMintContainer,
  tertiaryContainer = Color(0xFF334A40),
  onTertiaryContainer = NaturalSageLight,
  background = NaturalDarkBg,
  onBackground = Color(0xFFF1F5F9),
  surface = NaturalDarkSurface,
  onSurface = Color(0xFFF1F5F9),
  surfaceVariant = NaturalDarkSurfaceVariant,
  onSurfaceVariant = Color(0xFF94A3B8),
  outline = Color(0xFF3B4D44),
  outlineVariant = Color(0xFF28322D),
  error = Color(0xFFF87171),
  errorContainer = Color(0xFF450A0A),
  onErrorContainer = Color(0xFFFECACA)
)

@Composable
fun MindCareTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false, // Force custom calm palette by default
  content: @Composable () -> Unit,
) {
  val colorScheme = when {
    dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
      val context = LocalContext.current
      if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    }
    darkTheme -> DarkColorScheme
    else -> LightColorScheme
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

