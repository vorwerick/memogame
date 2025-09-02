package cz.appwizards.memogame.component

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class CloudComponent(val left: Boolean, val speed: Int) : Component<CloudComponent> {
    companion object : ComponentType<CloudComponent>()

    override fun type(): ComponentType<CloudComponent> {
        return CloudComponent
    }

}
