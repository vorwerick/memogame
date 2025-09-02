package cz.appwizards.memogame.systems.renderer

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.area.CircleComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent
import cz.appwizards.memogame.component.texture.CardTextureComponent
import cz.appwizards.memogame.component.texture.EmblemTextureComponent

class CardRendererSystem(val shapeRenderer: ShapeRenderer = inject(), val spriteBatch: SpriteBatch = inject()) :
    IntervalSystem() {
    override fun onTick() {
        val cardFamily =
            world.family { all(CardComponent, PositionComponent).any(RectangleComponent, CircleComponent) }



        with(spriteBatch) {
            begin()
            color = Color.WHITE
            cardFamily.forEach { card ->
                val shown = card[CardComponent].shown
                val emblem = card[CardComponent].cardEmblem
                val originWidth = card[RectangleComponent].originWidth
                val originHeight = card[RectangleComponent].originHeight
                val width = card[RectangleComponent].width
                val height = card[RectangleComponent].height
                val x = card[PositionComponent].x - (width / 2) + (originWidth / 2)
                val y = card[PositionComponent].y - (height / 2) + (originHeight / 2)

                var backTexture: TextureRegion? = null
                var frontTexture: TextureRegion? = null
                if (card.has(CardTextureComponent)) {
                    backTexture = card[CardTextureComponent].backTextureRegion
                    frontTexture = card[CardTextureComponent].frontTextureRegion
                }

                val emblemTexture = card[EmblemTextureComponent].emblemTextureRegion


                if (shown) {
                    frontTexture?.let {
                        draw(frontTexture, x, y, width, height)
                    }
                    draw(emblemTexture, x, y, width, height)
                } else {
                    backTexture?.let {
                        draw(backTexture, x, y, width, height)
                    }
                }
            }

            end()
        }


    }
}
