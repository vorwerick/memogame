package cz.appwizards.memogame.component.area

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class CircleComponent(val radius: Int) : Component<CircleComponent> {
    companion object : ComponentType<CircleComponent>()

    override fun type(): ComponentType<CircleComponent> {
        return CircleComponent
    }

}
