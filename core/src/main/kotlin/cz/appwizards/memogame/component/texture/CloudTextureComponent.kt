package cz.appwizards.memogame.component.texture

import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class CloudTextureComponent(val cloudTextureRegion: TextureRegion) : Component<CloudTextureComponent> {
    companion object : ComponentType<CloudTextureComponent>()

    override fun type(): ComponentType<CloudTextureComponent> {
        return CloudTextureComponent
    }

}
