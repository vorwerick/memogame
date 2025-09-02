package cz.appwizards.memogame.component

import com.github.quillraven.fleks.Component
import com.github.quillraven.fleks.ComponentType
import cz.appwizards.memogame.domain.CardEmblem

class CardComponent(val cardEmblem: CardEmblem, var shown: Boolean = false) : Component<CardComponent> {
    companion object : ComponentType<CardComponent>()

    override fun type(): ComponentType<CardComponent> {
        return CardComponent
    }

}
