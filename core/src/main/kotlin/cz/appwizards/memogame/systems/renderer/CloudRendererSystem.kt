package cz.appwizards.memogame.systems.renderer

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.texture.CloudTextureComponent
import ktx.graphics.copy

class CloudRendererSystem(val shapeRenderer: ShapeRenderer = inject(), val spriteBatch: SpriteBatch = inject()) :
    IntervalSystem() {
    override fun onTick() {
        val cloudFamily =
            world.family { all(CloudTextureComponent, PositionComponent) }


        spriteBatch.begin()
        spriteBatch.color = Color.WHITE.copy(alpha = 0.9f)
        cloudFamily.forEach { card ->
            val x = card[PositionComponent].x
            val y = card[PositionComponent].y

            val texture = card[CloudTextureComponent].cloudTextureRegion

            spriteBatch.draw(texture, x, y)

        }


        spriteBatch.end()
    }
}
