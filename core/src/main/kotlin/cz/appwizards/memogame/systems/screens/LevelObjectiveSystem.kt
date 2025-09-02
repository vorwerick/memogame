package cz.appwizards.memogame.systems.screens


import com.github.quillraven.fleks.IntervalSystem
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent
import cz.appwizards.memogame.component.button.ButtonComponent
import cz.appwizards.memogame.resources.GameState
import cz.appwizards.memogame.systems.CoreSystem

/****
System which checks objective of the level, when its reached its stops itself and let it on the following UIs
 **/
class LevelObjectiveSystem : IntervalSystem() {


    override fun onInit() {
        super.onInit()
    }

    private fun onGameEnd() {

        world.entity {
            it += ButtonComponent("Restart", {
            }, {}, {})
            it += PositionComponent(0f, 0f)
            it += RectangleComponent(32f, 32f)

        }

        world.system<CoreSystem>().gameState = GameState.Finished()


    }

    override fun onTick() {
        checkIfAnyCardExists()
    }

    private fun checkIfAnyCardExists() {
        val cards = world.family { all(CardComponent, PositionComponent) }
        if (cards.isEmpty) {
            enabled = false //disable self
            onGameEnd()
            return
        }
    }

}
