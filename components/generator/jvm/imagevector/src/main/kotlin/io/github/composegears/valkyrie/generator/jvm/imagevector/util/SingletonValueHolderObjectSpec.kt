package io.github.composegears.valkyrie.generator.jvm.imagevector.util

import com.squareup.kotlinpoet.CodeBlock
import com.squareup.kotlinpoet.KModifier
import com.squareup.kotlinpoet.TypeName
import io.github.composegears.valkyrie.generator.jvm.ext.objectBuilder
import io.github.composegears.valkyrie.generator.jvm.ext.propertySpecBuilder

internal fun String.objectHolderName() = "Holder$this"

internal fun singletonObjectValueWrapperSpec(
    name: String,
    type: TypeName,
    valueName: String,
    valueInitializer: CodeBlock
) = objectBuilder(name = name) {
    addModifiers(KModifier.PRIVATE)
    addProperty(
        propertySpecBuilder(
            name = valueName,
            type = type,
        ) {
            initializer(valueInitializer)
        }
    )
}
