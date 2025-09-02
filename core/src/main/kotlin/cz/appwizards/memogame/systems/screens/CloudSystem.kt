package cz.appwizards.memogame.systems.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.github.quillraven.fleks.Entity
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.IteratingSystem
import com.github.quillraven.fleks.World.Companion.family
import cz.appwizards.memogame.component.CloudComponent
import cz.appwizards.memogame.component.ScreenComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.texture.CloudTextureComponent
import kotlin.random.Random

class CloudSystem : IteratingSystem(family { all(PositionComponent, CloudComponent) }) {

    var score = 0


    override fun onTickEntity(entity: Entity) {
        val speed = entity[CloudComponent].speed
        val left = entity[CloudComponent].left
        if (left) {
            entity[PositionComponent].x -= speed * Gdx.graphics.deltaTime
        } else {
            entity[PositionComponent].x += speed * Gdx.graphics.deltaTime
        }

        if (entity[CloudComponent].left) {
            if (entity[PositionComponent].x <= -400f) entity.remove()
        } else {
            if (entity[PositionComponent].x >= Gdx.graphics.width + 400f) entity.remove()

        }

    }

    override fun onTick() {
        super.onTick()


        if (world.family { all(CloudTextureComponent, PositionComponent) }.numEntities < 10) world.entity {
            val left = Random.nextBoolean()
            val y = Random.nextInt(-100, Gdx.graphics.height - 100).toFloat()
            it += CloudTextureComponent(TextureRegion(Texture("cloud${Random.nextInt(1, 5)}.png")))

            it += CloudComponent(true, Random.nextInt(10, 70))

            if (left) {
                it += PositionComponent(Gdx.graphics.width + 400f, y)
            } else {
                it += PositionComponent(-400 - 0f, y)
            }
        }

    }
}
