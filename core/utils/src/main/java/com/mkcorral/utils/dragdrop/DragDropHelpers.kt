package com.mkcorral.utils.dragdrop

import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.zIndex

fun Modifier.dragHandle(
    dragDropState: DragDropState,
    itemIndex: Int,
    key: Any,
): Modifier =
    this
        .then(
            Modifier.pointerInput(key) {
                detectDragGesturesAfterLongPress(
                    onDragStart = { offset ->
                        dragDropState.onDragStart(itemIndex, key, offset)
                    },
                    onDrag = { change, offset ->
                        change.consume()
                        dragDropState.onDrag(offset = offset)
                    },
                    onDragEnd = { dragDropState.onDragInterrupted() },
                    onDragCancel = { dragDropState.onDragInterrupted() },
                )
            },
        )

@Composable
fun LazyItemScope.DraggableItem(
    dragDropState: DragDropState,
    index: Int,
    key: Any,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.(isDragging: Boolean) -> Unit,
) {
    val dragging = dragDropState.draggingItemKey == key

    val draggingModifier =
        if (dragging) {
            Modifier
                .zIndex(1f)
                .graphicsLayer { translationY = dragDropState.draggingItemOffset }
        } else if (index == dragDropState.previousIndexOfDraggedItem) {
            Modifier
                .zIndex(1f)
                .graphicsLayer { translationY = dragDropState.previousItemOffset.value }
        } else {
            Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null)
        }

    Column(modifier = modifier.then(draggingModifier)) { content(dragging) }
}
