package cz.appwizards.memogame.component.texture

import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType

class CardTextureComponent(val frontTextureRegion: TextureRegion, val backTextureRegion: TextureRegion) :
    Component<CardTextureComponent> {
    companion object : ComponentType<CardTextureComponent>()

    override fun type(): ComponentType<CardTextureComponent> {
        return CardTextureComponent
    }

}
