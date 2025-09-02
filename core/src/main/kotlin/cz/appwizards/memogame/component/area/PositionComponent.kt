package cz.appwizards.memogame.component.area

import com.badlogic.gdx.math.Vector2
import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class PositionComponent(var x: Float, var y: Float) : Component<PositionComponent> {
    companion object : ComponentType<PositionComponent>()

    override fun type(): ComponentType<PositionComponent> {
        return PositionComponent
    }

}
