package io.github.composegears.valkyrie.icons

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

val ValkyrieIcons.Filled.FlatPackage: ImageVector
    get() = HolderFlatPackage.iconValue

private object HolderFlatPackage {
    val iconValue: ImageVector = ImageVector.Builder(
        name = "Filled.FlatPackage",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 18f,
        viewportHeight = 18f
    ).build()
}
