package cz.appwizards.memogame.component.texture

import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class EmblemTextureComponent(val emblemTextureRegion: TextureRegion) : Component<EmblemTextureComponent> {
    companion object : ComponentType<EmblemTextureComponent>()

    override fun type(): ComponentType<EmblemTextureComponent> {
        return EmblemTextureComponent
    }

}
