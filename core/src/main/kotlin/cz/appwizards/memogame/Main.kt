package cz.appwizards.memogame

import com.badlogic.gdx.Application
import com.badlogic.gdx.Game
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.github.quillraven.fleks.configureWorld
import cz.appwizards.memogame.resources.FontResource
import cz.appwizards.memogame.systems.BootSystem
import cz.appwizards.memogame.systems.CoreSystem
import cz.appwizards.memogame.systems.FinishGameSystem
import cz.appwizards.memogame.systems.SpraySystem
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
import ktx.app.KtxGame
import ktx.app.KtxScreen
import ktx.app.clearScreen
import ktx.async.KtxAsync

class Main : KtxGame<KtxScreen>() {


    private val world by lazy {
        configureWorld {
            injectables {
                add(ShapeRenderer())
                add(SpriteBatch())
                add(FontResource())
            }
            systems {
                add(BootSystem())

                add(CoreSystem())
                add(ButtonSystem())

                add(FlipCardAnimationSystem())
                add(BounceCardAnimationSystem())

                add(CardSystem())
                add(ScoreSystem())
                add(CloudSystem())
                add(SpraySystem())
                add(LevelObjectiveSystem())
                add(FinishGameSystem())

                add(CloudRendererSystem())
                add(CardRendererSystem())
                add(SprayRendererSystem())
                add(CardDebugRendererSystem())
                add(ScoreRendererSystem())



                add(StartSystem())
            }

        }
    }

    override fun create() {
        super.create()
        KtxAsync.initiate()




    }

    override fun render() {
        clearScreen(red = 0.5f, green = 0.60f, blue = 0.99f)
        world.update(Gdx.graphics.deltaTime)
    }


    override fun dispose() {
        world.dispose()
    }

    override fun resize(width: Int, height: Int) {
        super.resize(width, height)
    }
}
