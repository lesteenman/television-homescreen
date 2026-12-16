package me.steenman.tvlauncher.ui

import android.view.KeyEvent as AndroidKeyEvent
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.tv.material3.ListItem
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.SurfaceDefaults
import androidx.tv.material3.Text
import me.steenman.tvlauncher.R
import me.steenman.tvlauncher.data.LauncherApp

/** Long-press menu for an app card. Move actions only appear for favorites; "Remove" is last. */
@Composable
fun AppActionSheet(
    app: LauncherApp,
    isFavorite: Boolean,
    canMoveLeft: Boolean,
    canMoveRight: Boolean,
    onDismiss: () -> Unit,
    onAddFavorite: () -> Unit,
    onRemoveFavorite: () -> Unit,
    onMoveLeft: () -> Unit,
    onMoveRight: () -> Unit,
    onAppInfo: () -> Unit,
) {
    Dialog(onDismissRequest = onDismiss) {
        val firstItem = remember { FocusRequester() }
        val first = Modifier.focusRequester(firstItem)
        val ignoreHeldSelect = remember { HeldSelectFilter() }

        Surface(
            shape = RoundedCornerShape(16.dp),
            colors = SurfaceDefaults.colors(containerColor = Color(0xF0101C2A)),
            modifier = Modifier
                .width(360.dp)
                .onPreviewKeyEvent { ignoreHeldSelect.consumes(it) },
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = app.label,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(start = 12.dp, bottom = 8.dp),
                )
                // "Remove" comes last and never has initial focus: one stray OK after a long press
                // (a child holding the button, then pressing again) would otherwise drop the favorite.
                val items = buildList {
                    if (isFavorite) {
                        if (canMoveLeft) add(R.string.move_left to onMoveLeft)
                        if (canMoveRight) add(R.string.move_right to onMoveRight)
                        add(R.string.app_info to onAppInfo)
                        add(R.string.remove_favorite to onRemoveFavorite)
                    } else {
                        add(R.string.add_favorite to onAddFavorite)
                        add(R.string.app_info to onAppInfo)
                    }
                }
                items.forEachIndexed { index, (label, action) ->
                    ActionItem(label, action, onDismiss, if (index == 0) first else Modifier)
                }
            }
        }

        LaunchedEffect(Unit) { runCatching { firstItem.requestFocus() } }
    }
}

/**
 * The menu opens while OK is still held. The remote keeps sending repeated key-downs and
 * finally a key-up for that same hold; without this filter they would pick the focused item.
 * Select-key events are swallowed until the menu sees a fresh key press of its own.
 */
private class HeldSelectFilter {
    private var armed = false

    fun consumes(event: KeyEvent): Boolean {
        if (armed) return false
        if (event.type == KeyEventType.KeyDown && event.nativeKeyEvent.repeatCount == 0) {
            armed = true
            return false
        }
        return event.nativeKeyEvent.keyCode in SELECT_KEYS
    }

    private companion object {
        val SELECT_KEYS = setOf(
            AndroidKeyEvent.KEYCODE_DPAD_CENTER,
            AndroidKeyEvent.KEYCODE_ENTER,
            AndroidKeyEvent.KEYCODE_NUMPAD_ENTER,
        )
    }
}

@Composable
private fun ActionItem(
    @StringRes label: Int,
    onClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ListItem(
        selected = false,
        onClick = {
            onClick()
            onDismiss()
        },
        headlineContent = { Text(stringResource(label)) },
        modifier = modifier,
    )
}
