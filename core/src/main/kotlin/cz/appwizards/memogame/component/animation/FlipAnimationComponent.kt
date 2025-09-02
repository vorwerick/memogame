package cz.appwizards.memogame.component.animation

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class FlipAnimationComponent(
    var start: Float = 0f,
    var end: Float,
    val duration: Float = 0.5f,
    var delay: Float = 0f,
    val transform: (value: Float, reversed: Boolean) -> Unit,
) :
    Component<FlipAnimationComponent> {

    var value: Float = 0f
    var reversed: Boolean = false

    companion object : ComponentType<FlipAnimationComponent>()

    override fun type(): ComponentType<FlipAnimationComponent> {
        return FlipAnimationComponent
    }

}
