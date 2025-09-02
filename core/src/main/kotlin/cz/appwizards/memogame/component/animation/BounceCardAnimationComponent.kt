package cz.appwizards.memogame.component.animation

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class BounceCardAnimationComponent(
    var start: Float = 0f,
    var end: Float,
    val duration: Float = 0.5f,
    var delay: Float = 0f,
    val transform: (value: Float) -> Unit,
    val onAnimationEnd: () -> Unit,
) :
    Component<BounceCardAnimationComponent> {

    var reversed: Boolean = false
    var value: Float = 0f

    companion object : ComponentType<BounceCardAnimationComponent>()

    override fun type(): ComponentType<BounceCardAnimationComponent> {
        return BounceCardAnimationComponent
    }

}
