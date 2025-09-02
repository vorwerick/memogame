package cz.appwizards.memogame.systems.renderer

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.domain.CardEmblem
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.area.CircleComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent
import cz.appwizards.memogame.component.texture.CardTextureComponent
import cz.appwizards.memogame.component.texture.EmblemTextureComponent

class CardDebugRendererSystem(val shapeRenderer: ShapeRenderer = inject(), val spriteBatch: SpriteBatch = inject()) :
    IntervalSystem() {
    override fun onTick() {
        val cardFamily =
            world.family { all(CardComponent, PositionComponent).any(RectangleComponent, CircleComponent) }
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled)
        shapeRenderer.color = Color.WHITE
        cardFamily.forEach { card ->
            val shown = card[CardComponent].shown
            val emblem = card[CardComponent].cardEmblem
            val x = card[PositionComponent].x
            val y = card[PositionComponent].y
            val width = card[RectangleComponent].width
            val height = card[RectangleComponent].height


            shapeRenderer.color = when (emblem) {
                CardEmblem.CHICK -> Color.RED
                CardEmblem.FOX -> Color.GREEN
                CardEmblem.MOUSE -> Color.BROWN
                CardEmblem.CAT -> Color.BLUE
                CardEmblem.PIG -> Color.ORANGE
                CardEmblem.RABBIT -> Color.CYAN
                CardEmblem.BEAR -> Color.FIREBRICK
                CardEmblem.COW -> Color.PINK
                CardEmblem.DOG -> Color.FOREST
                CardEmblem.DRAGON -> Color.ORANGE
                CardEmblem.MONKEY -> Color.MAROON
                CardEmblem.RAT -> Color.MAGENTA
            }

            if (!shown) {
                shapeRenderer.color = Color.BLACK
            }


            shapeRenderer.rect(x, y, width, height)

        }

        shapeRenderer.end()

        spriteBatch.begin()
        spriteBatch.color = Color.WHITE
        cardFamily.forEach { card ->
            val shown = card[CardComponent].shown
            val emblem = card[CardComponent].cardEmblem
            val x = card[PositionComponent].x
            val y = card[PositionComponent].y
            val width = card[RectangleComponent].width
            val height = card[RectangleComponent].height
            val backTexture = card[CardTextureComponent].backTextureRegion
            val frontTexture = card[CardTextureComponent].frontTextureRegion
            val emblemTexture = card[EmblemTextureComponent].emblemTextureRegion


            if (shown) {
                spriteBatch.draw(frontTexture, x, y, width, height)
                spriteBatch.draw(emblemTexture, x, y, width, height)
            } else {
                spriteBatch.draw(backTexture, x, y, width, height)
            }
        }


        spriteBatch.end()
    }
}
