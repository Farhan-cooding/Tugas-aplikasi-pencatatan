package com.farhanfrozen.catatankuliah.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SkemaWarnaTerang = lightColorScheme(
    primary = BiruUtama,
    onPrimary = DiAtasBiruUtama,
    primaryContainer = KontainerBiru,
    onPrimaryContainer = DiAtasKontainerBiru,
    secondary = BiruSekunder,
    onSecondary = DiAtasBiruSekunder,
    secondaryContainer = KontainerBiruMuda,
    onSecondaryContainer = DiAtasKontainerBiruMuda,
    tertiary = BiruAksen,
    background = LatarTerang,
    onBackground = TeksUtamaTerang,
    surface = PermukaanTerang,
    onSurface = TeksUtamaTerang,
    outline = GarisBiruTipis,
    error = MerahError
)

private val SkemaWarnaGelap = darkColorScheme(
    primary = BiruUtamaGelap,
    onPrimary = DiAtasBiruUtamaGelap,
    primaryContainer = KontainerBiruGelap,
    onPrimaryContainer = DiAtasKontainerBiruGelap,
    secondary = BiruSekunderGelap,
    onSecondary = DiAtasBiruUtamaGelap,
    secondaryContainer = KontainerBiruGelap,
    onSecondaryContainer = DiAtasKontainerBiruGelap,
    tertiary = BiruUtamaGelap,
    background = LatarGelap,
    onBackground = TeksUtamaGelap,
    surface = PermukaanGelap,
    onSurface = TeksUtamaGelap,
    outline = KontainerBiruGelap,
    error = MerahError
)

@Composable
fun CatatanKuliahTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) SkemaWarnaGelap else SkemaWarnaTerang

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}