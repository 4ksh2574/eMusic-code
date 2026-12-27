/*
 * eMusic artwork placeholder.
 *
 * The placeholder intentionally contains no app logo or watermark. It is used
 * whenever remote artwork is still loading or cannot be retrieved.
 */

package com.axo.emusic.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.painter.Painter
import com.axo.emusic.ui.theme.LocalForceDarkText
import com.axo.emusic.ui.theme.LocalIsDarkTheme

@Composable
fun rememberHolderPainter(square: Boolean = false): Painter {
    val dark = LocalForceDarkText.current || LocalIsDarkTheme.current
    val background = if (dark) Color(0xFF202124) else Color(0xFFF1F3F5)
    return remember(background, square) { NeutralArtworkPainter(background, square) }
}

private class NeutralArtworkPainter(
    private val background: Color,
    square: Boolean,
) : Painter() {
    override val intrinsicSize: Size =
        if (square) Size(256f, 256f) else Size.Unspecified

    override fun DrawScope.onDraw() {
        drawRect(background)
    }
}
