package cz.appwizards.memogame.component

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class ScreenComponent : Component<ScreenComponent> {
    companion object : ComponentType<ScreenComponent>()

    override fun type(): ComponentType<ScreenComponent> {
        return ScreenComponent
    }

}
