package io.github.composegears.valkyrie.icons

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

public val WithoutPath: ImageVector
    get() = HolderWithoutPath.iconValue

private object HolderWithoutPath {
    public val iconValue: ImageVector = ImageVector.Builder(
        name = "WithoutPath",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 18f,
        viewportHeight = 18f
    ).build()
}
