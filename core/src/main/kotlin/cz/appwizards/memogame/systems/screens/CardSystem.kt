package cz.appwizards.memogame.systems.screens

import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.badlogic.gdx.math.Vector2
import com.github.quillraven.fleks.Entity
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.family
import cz.appwizards.memogame.domain.CardEmblem
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.animation.BounceCardAnimationComponent
import cz.appwizards.memogame.component.animation.FlipAnimationComponent
import cz.appwizards.memogame.component.button.ButtonComponent
import cz.appwizards.memogame.component.area.CircleComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent
import cz.appwizards.memogame.component.texture.CardTextureComponent
import cz.appwizards.memogame.component.texture.EmblemTextureComponent
import kotlin.random.Random

val cardFamily = family { all(ButtonComponent, PositionComponent).any(RectangleComponent, CircleComponent) }

class CardSystem : IntervalSystem() {

    var waitTime = 1f

    fun onClickCard(entity: Entity) {
        if(entity[CardComponent].shown ){
            return //shown card cannot open
        }
        val shownCards =
            world.family { all(CardComponent) }
                .filter { card -> card[CardComponent].shown }
        if (shownCards.size < 2) {

            openCard(entity)
        }

    }

    fun openCard(entity: Entity) {
        entity.configure {
            it += FlipAnimationComponent(
                entity[RectangleComponent].originWidth,
                10f,
                duration = 0.3f,
            ) { value, reversed ->
                entity[RectangleComponent].width = value
                entity[CardComponent].shown = reversed
            }
        }
    }

    fun closeCard(entity: Entity) {
        entity.configure {
            it += FlipAnimationComponent(
                entity[RectangleComponent].originWidth,
                6f,
                duration = 0.3f,
                Random.nextFloat() * 0.3f
            ) { value, reversed ->
                entity[RectangleComponent].width = value
                entity[CardComponent].shown = !reversed
            }
        }
    }


    fun createCard(position: Vector2, width: Float, height: Float, cardEmblem: CardEmblem) {
        world.entity { entity ->
            entity += CardComponent(cardEmblem, false)
            entity += ButtonComponent("", {
                world.system<CardSystem>().onClickCard(entity)
            }, {}, {})
            entity += PositionComponent(position.x, position.y)
            entity += RectangleComponent(width, height)
            entity += CardTextureComponent(TextureRegion(Texture("card.png")), TextureRegion(Texture("card_back.png")))
            entity += EmblemTextureComponent(TextureRegion(Texture("animals/${cardEmblem.name.lowercase()}.png")))

        }
    }

    override fun onTick() {
        val shownCards =
            world.family { all(CardComponent, PositionComponent) }
                .filter { card -> card[CardComponent].shown }

        if (shownCards.size == 2) {
            waitTime -= deltaTime
            if (waitTime <= 0f) {
                waitTime = 0f
                val same =
                    areSameCards(shownCards[0][CardComponent].cardEmblem, shownCards[1][CardComponent].cardEmblem)
                if (same) {
                    for (i in 0 until shownCards.size) {
                        val card = shownCards[i]

                        card.configure {
                            it -= CardTextureComponent
                            it += BounceCardAnimationComponent(0f, 4f, 0.2f, 0f, { progress ->
                                it[RectangleComponent].width += progress
                                it[RectangleComponent].height += progress
                            }) {
                                card.remove()
                            }
                        }


                    }
                    world.system<ScoreSystem>().addScore( 10)

                } else {
                    shownCards.forEach {
                        closeCard(it)
                    }
                }
                waitTime = 1f
            }

        }

    }

    private fun areSameCards(card1: CardEmblem, card2: CardEmblem): Boolean {
        return card1 == card2
    }

    fun removeCards() {
        waitTime = 1f
        val cards = world.family { all(CardComponent, PositionComponent) }
        cards.forEach { card ->
            card.remove()
        }
    }


}
