package io.github.aedev.flow.ui.components.layout.navigation

import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * "Liquid glass" edge: a thin specular rim that is bright at the top-left and fades out
 * toward the bottom-right, like light catching the edge of a glass pill.
 * Pair it with a translucent container colour.
 */
internal fun Modifier.glassBorder(): Modifier =
    border(
        width = 1.dp,
        brush =
            Brush.linearGradient(
                colors =
                    listOf(
                        Color.White.copy(alpha = 0.55f),
                        Color.White.copy(alpha = 0.08f),
                        Color.White.copy(alpha = 0.30f),
                    ),
            ),
        shape = CircleShape,
    )
