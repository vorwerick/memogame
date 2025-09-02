package cz.appwizards.memogame.component.area

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class RectangleComponent(
    val originWidth: Float,
    val originHeight: Float,
    var width: Float = originWidth,
    var height: Float = originHeight
) : Component<RectangleComponent> {
    companion object : ComponentType<RectangleComponent>()

    override fun type(): ComponentType<RectangleComponent> {
        return RectangleComponent
    }

}
