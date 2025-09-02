package cz.appwizards.memogame.systems

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input

import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.resources.FontResource
import cz.appwizards.memogame.systems.renderer.CardDebugRendererSystem


class FinishGameSystem(val fontResource: FontResource = inject<FontResource>()) : IntervalSystem() {

    var renderDebug = false

    override fun onInit() {
        super.onInit()
        fontResource.load()


//        world.system<SpraySystem>().createSpray()

    }

    override fun onTick() {
        world.system<CardDebugRendererSystem>().enabled = renderDebug

        if (Gdx.input.isKeyJustPressed(Input.Keys.F1)) {
            renderDebug = !renderDebug

        }
    }

    private fun switchRenderDebug() {
        if (renderDebug) {

        }
    }

}
