package io.github.composegears.valkyrie.icons.colored

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import io.github.composegears.valkyrie.icons.ValkyrieIcons

val ValkyrieIcons.Colored.WithoutPath: ImageVector
    get() = HolderWithoutPath.iconValue

private object HolderWithoutPath {
    val iconValue: ImageVector = ImageVector.Builder(
        name = "Colored.WithoutPath",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 18f,
        viewportHeight = 18f
    ).build()
}
