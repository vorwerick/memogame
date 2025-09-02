package cz.appwizards.memogame.component

import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class SprayComponent(var rotation: Float, val speed: Int, val textureRegion: TextureRegion) : Component<SprayComponent> {
    companion object : ComponentType<SprayComponent>()

    override fun type(): ComponentType<SprayComponent> {
        return SprayComponent
    }

}
