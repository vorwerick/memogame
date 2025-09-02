package cz.appwizards.memogame.component.button

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType
import com.github.quillraven.fleks.World

class ButtonComponent(
    val title: String,
    val onClick: World.(Unit) -> Unit,
    val onEntered: World.(Unit) -> Unit,
    val onLeft: World.(Unit) -> Unit,
    var hovered: Boolean = false,
) : Component<ButtonComponent> {
    companion object : ComponentType<ButtonComponent>()

    override fun type(): ComponentType<ButtonComponent> {
        return ButtonComponent
    }

}
