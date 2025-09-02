package cz.appwizards.memogame.component.button

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType
import com.github.quillraven.fleks.World
import kotlin.reflect.KProperty
import kotlin.reflect.KProperty1

class TextLabelComponent(
    val title: String,
    var scale: Float = 1f,
    val valueProvider: () -> String,
) : Component<TextLabelComponent> {
    companion object : ComponentType<TextLabelComponent>()

    override fun type(): ComponentType<TextLabelComponent> {
        return TextLabelComponent
    }

}
