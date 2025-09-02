package cz.appwizards.memogame.systems

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input

import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.resources.FontResource
import cz.appwizards.memogame.resources.GameState
import cz.appwizards.memogame.systems.renderer.CardDebugRendererSystem
import cz.appwizards.memogame.systems.renderer.SprayRendererSystem
import cz.appwizards.memogame.systems.screens.CardSystem
import cz.appwizards.memogame.systems.screens.LevelObjectiveSystem


class CoreSystem(val fontResource: FontResource = inject<FontResource>()) : IntervalSystem() {

    var renderDebug = false
    var gameState: GameState = GameState.Prepare()

    override fun onInit() {
        super.onInit()
        fontResource.load()


//        world.system<SpraySystem>().createSpray()

    }

    override fun onTick() {
        world.system<LevelObjectiveSystem>().enabled = gameState is GameState.Play
        world.system<CardSystem>().enabled = gameState is GameState.Play

        world.system<FinishGameSystem>().enabled = gameState is GameState.Finished
        world.system<SpraySystem>().enabled = gameState is GameState.Finished
        world.system<SprayRendererSystem>().enabled = gameState is GameState.Finished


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
