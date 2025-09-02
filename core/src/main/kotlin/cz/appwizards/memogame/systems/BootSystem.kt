package cz.appwizards.memogame.systems

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input

import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.resources.FontResource
import cz.appwizards.memogame.resources.GameState
import cz.appwizards.memogame.systems.animation.BounceCardAnimationSystem
import cz.appwizards.memogame.systems.animation.FlipCardAnimationSystem
import cz.appwizards.memogame.systems.renderer.CardDebugRendererSystem
import cz.appwizards.memogame.systems.renderer.CardRendererSystem
import cz.appwizards.memogame.systems.renderer.CloudRendererSystem
import cz.appwizards.memogame.systems.renderer.ScoreRendererSystem
import cz.appwizards.memogame.systems.renderer.SprayRendererSystem
import cz.appwizards.memogame.systems.screens.ButtonSystem
import cz.appwizards.memogame.systems.screens.CardSystem
import cz.appwizards.memogame.systems.screens.CloudSystem
import cz.appwizards.memogame.systems.screens.LevelObjectiveSystem
import cz.appwizards.memogame.systems.screens.ScoreSystem
import cz.appwizards.memogame.systems.screens.StartSystem


class BootSystem(val fontResource: FontResource = inject<FontResource>()) : IntervalSystem() {

    var renderDebug = false
    var gameState: GameState = GameState.Prepare()

    override fun onInit() {
        super.onInit()
        fontResource.load()


    }

    override fun onTick() {

    }


}
