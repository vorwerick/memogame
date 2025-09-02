package cz.appwizards.memogame.systems.renderer

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.GlyphLayout
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.SprayComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.resources.FontResource

class SprayRendererSystem(
    val shapeRenderer: ShapeRenderer = inject(),
    val spriteBatch: SpriteBatch = inject(),
    val fontResource: FontResource = inject()
) :
    IntervalSystem() {


    override fun onTick() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled)
        shapeRenderer.color = Color.BLACK




        shapeRenderer.end()


        val sprays =
            world.family { all(SprayComponent, PositionComponent) }


        spriteBatch.begin()
        spriteBatch.color = Color.WHITE

        sprays.forEach { spray ->


            val x = spray[PositionComponent].x
            val y = spray[PositionComponent].y
            val speed = spray[SprayComponent].speed
            val rotation = spray[SprayComponent].rotation
            val texture = spray[SprayComponent].textureRegion

            val baseWidth = texture.regionWidth.toFloat() * 1.5f
            val baseHeight = texture.regionWidth.toFloat() * 1.5f


            spriteBatch.draw(
                texture,
                x - (baseWidth / 2),
                y - (baseHeight / 2),
                baseWidth / 2,
                (baseHeight / 2),
                baseWidth,
                baseHeight, 1f, 1f, rotation
            )



        }



        spriteBatch.end()


    }
}
