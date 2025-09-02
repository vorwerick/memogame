package cz.appwizards.memogame.systems

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.github.quillraven.fleks.Entity

import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.IteratingSystem
import com.github.quillraven.fleks.World.Companion.family
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.component.SprayComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.button.TextLabelComponent
import cz.appwizards.memogame.resources.FontResource
import cz.appwizards.memogame.systems.renderer.CardDebugRendererSystem


class SpraySystem(val fontResource: FontResource = inject<FontResource>()) :
    IteratingSystem(family = family { all(PositionComponent, SprayComponent) }) {

    fun createSpray() {
        if (world.family { all(SprayComponent) }.numEntities > 0) return
        world.entity {
            it += PositionComponent(Gdx.graphics.width / 2f, Gdx.graphics.height / 2f)
            it += SprayComponent(0f, 5, TextureRegion(Texture("spray.png")))
        }
        world.entity {
            it += PositionComponent(Gdx.graphics.width / 2f, Gdx.graphics.height / 2f)
            it += TextLabelComponent("Done!", 2f, { return@TextLabelComponent "" })
        }
    }

    override fun onTickEntity(entity: Entity) {
        entity[SprayComponent].rotation += Gdx.graphics.deltaTime * entity[SprayComponent].speed
    }

    fun destroySpray() {
        world.family { all(SprayComponent) }.forEach { it.remove() }
    }

}
