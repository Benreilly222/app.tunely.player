package io.github.aedev.flow.ui.screens.music

import androidx.annotation.StringRes
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.automirrored.rounded.QueueMusic
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.aedev.flow.R
import java.time.LocalTime

@StringRes
private fun greetingRes(hour: Int): Int =
    when (hour) {
        in 5..11 -> R.string.tunely_greeting_morning
        in 12..16 -> R.string.tunely_greeting_afternoon
        in 17..21 -> R.string.tunely_greeting_evening
        else -> R.string.tunely_greeting_night
    }

/** Tunely's music home header: a greeting, a search bar and quick ways in. */
@Composable
internal fun MusicHomeHeader(
    onSearchClick: () -> Unit,
    onRecognizeClick: () -> Unit,
    onPlaylistsClick: () -> Unit,
    onMoodsClick: () -> Unit,
    showRecognize: Boolean,
    modifier: Modifier = Modifier,
) {
    val greeting = remember { greetingRes(LocalTime.now().hour) }
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(
            text = stringResource(greeting),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = stringResource(R.string.tunely_home_prompt),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(16.dp))
        Surface(
            onClick = onSearchClick,
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.tunely_search_hint),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.horizontalScroll(rememberScrollState()),
        ) {
            if (showRecognize) {
                QuickChip(R.string.tunely_chip_identify, Icons.Rounded.Mic, onRecognizeClick)
            }
            QuickChip(R.string.tunely_chip_playlists, Icons.AutoMirrored.Rounded.QueueMusic, onPlaylistsClick)
            QuickChip(R.string.tunely_chip_moods, Icons.Rounded.GraphicEq, onMoodsClick)
        }
    }
}

@Composable
private fun QuickChip(
    @StringRes label: Int,
    icon: ImageVector,
    onClick: () -> Unit,
) {
    AssistChip(
        onClick = onClick,
        label = { Text(stringResource(label)) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(AssistChipDefaults.IconSize),
            )
        },
        shape = MaterialTheme.shapes.extraLarge,
    )
}
