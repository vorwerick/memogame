package cz.appwizards.memogame.systems.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input
import com.badlogic.gdx.math.Vector2
import com.github.quillraven.fleks.IntervalSystem
import cz.appwizards.memogame.domain.CardEmblem
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent
import cz.appwizards.memogame.component.button.ButtonComponent
import cz.appwizards.memogame.component.button.TextLabelComponent
import cz.appwizards.memogame.resources.GameState
import cz.appwizards.memogame.systems.CoreSystem
import cz.appwizards.memogame.systems.SpraySystem

class StartSystem : IntervalSystem(enabled = true) {

    override fun onInit() {
        super.onInit()
        createGui()
        createCards()
    }

    private fun createGui() {
        val widthCenter = 100f
        val heightPadding = Gdx.graphics.height - 100f
        world.entity {
            it += PositionComponent(widthCenter, heightPadding)
            it += TextLabelComponent("Score") {
                return@TextLabelComponent world.system<ScoreSystem>().stringScore()
            }
        }
        world.entity {
            it += ButtonComponent("Repeat", {
                restart()
            }, {}, {})
            it += PositionComponent(0f, 60f)
            it += RectangleComponent(32f, 32f)
        }
    }

    private fun restart() {
        world.system<ScoreSystem>().resetScore()
        world.system<CardSystem>().removeCards()
        createCards()
    }

    private fun createCards() {
        world.system<CoreSystem>().gameState = GameState.Play()

        val screenWidth = Gdx.graphics.width.toFloat()
        val screenHeight = Gdx.graphics.height.toFloat()
        val ratio = screenWidth / screenHeight


        val widthCount = 3
        val heightCount = 8

        val tileWidth = screenWidth / (widthCount * 1.3f)
        val tileHeight = tileWidth

        if ((widthCount * heightCount) % 2 != 0) throw Exception("Number of cards must be even")

        val total = (widthCount * heightCount)
        val emblems = mutableListOf<CardEmblem>()
        for (i in 0 until total / 2) {
            val e = CardEmblem.entries[i]
            repeat(2) {

                emblems.add(e)
            }
        }
        emblems.shuffle()

        val xStart = (screenWidth / 2f) - (widthCount * tileWidth / 2f)
        val yStart = (screenHeight / 2f) - (heightCount * tileHeight / 2f)

        for (x in 0 until widthCount) {
            for (y in 0 until heightCount) {
                world.system<CardSystem>()
                    .createCard(
                        Vector2(xStart + (x * tileWidth), yStart + (y * tileHeight)),
                        tileWidth - 10f,
                        tileHeight - 10f,
                        emblems[x * heightCount + y]
                    )
            }
        }


    }

    override fun onTick() {



    }

}
