package io.github.composegears.valkyrie.generator.jvm.imagevector.spec

import com.squareup.kotlinpoet.ClassName
import com.squareup.kotlinpoet.PropertySpec
import com.squareup.kotlinpoet.buildCodeBlock
import io.github.composegears.valkyrie.generator.jvm.ext.fileSpecBuilder
import io.github.composegears.valkyrie.generator.jvm.ext.getterFunSpecBuilder
import io.github.composegears.valkyrie.generator.jvm.ext.propertySpecBuilder
import io.github.composegears.valkyrie.generator.jvm.ext.removeExplicitModeCode
import io.github.composegears.valkyrie.generator.jvm.ext.setIndent
import io.github.composegears.valkyrie.generator.jvm.imagevector.ImageVectorSpecConfig
import io.github.composegears.valkyrie.generator.jvm.imagevector.ImageVectorSpecOutput
import io.github.composegears.valkyrie.generator.jvm.imagevector.util.ClassNames
import io.github.composegears.valkyrie.generator.jvm.imagevector.util.objectHolderName
import io.github.composegears.valkyrie.generator.jvm.imagevector.util.singletonObjectValueWrapperSpec
import io.github.composegears.valkyrie.ir.IrImageVector

private const val iconPropertyName = "iconValue"

internal class SingletonValueHolderObjectSpec(private val config: ImageVectorSpecConfig) {
    fun createAsSingletonHolder(irVector: IrImageVector): ImageVectorSpecOutput = with(config) {
        val iconPackClassName = resolveIconPackClassName()
        val packageName = resolvePackageName()
        val holderName = iconName.objectHolderName()

        val objectHolder = singletonObjectValueWrapperSpec(
            name = holderName,
            type = ClassNames.ImageVector,
            valueName = iconPropertyName,
            valueInitializer = buildCodeBlock {
                addImageVectorBlock(irVector = irVector)
            }
        )

        val fileSpec = fileSpecBuilder(
            packageName = packageName,
            fileName = iconName,
        ) {
            addProperty(
                propertySpec = iconProperty(
                    iconPackClassName = iconPackClassName,
                    holderName = holderName,
                )
            )
            addType(objectHolder)
            addPreview(
                iconPackClassName = iconPackClassName,
                packageName = packageName,
            )
            setIndent(indentSize)
        }

        return ImageVectorSpecOutput(
            content = when {
                useExplicitMode -> fileSpec.toString()
                else -> fileSpec.removeExplicitModeCode()
            },
            name = fileSpec.name,
        )
    }

    context(config: ImageVectorSpecConfig)
    private fun iconProperty(
        iconPackClassName: ClassName?,
        holderName: String,
    ): PropertySpec = propertySpecBuilder(name = config.iconName, type = ClassNames.ImageVector) {
        receiver(iconPackClassName)
        getter(
            getterFunSpecBuilder {
                addStatement("return %L.$iconPropertyName", holderName)
            }
        )
    }
}
