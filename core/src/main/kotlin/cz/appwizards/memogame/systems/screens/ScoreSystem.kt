package cz.appwizards.memogame.systems.screens

import com.badlogic.gdx.Gdx
import com.github.quillraven.fleks.Entity
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.IteratingSystem
import com.github.quillraven.fleks.World.Companion.family
import cz.appwizards.memogame.component.ScreenComponent
import cz.appwizards.memogame.component.animation.BounceCardAnimationComponent
import cz.appwizards.memogame.component.button.TextLabelComponent

class ScoreSystem : IntervalSystem(enabled = false) {

    private var score = 0

    fun addScore(value: Int) {
        score += value
        println("New score: $score")
        world.family { all(TextLabelComponent) }.forEach {
            bounceAnimation(it)
        }
    }

    fun bounceAnimation(e: Entity) {
        println("KOKOS")
        e.configure { entity ->
            entity += BounceCardAnimationComponent(1f, 1.15f, 0.2f, 0f, { transform ->
                entity[TextLabelComponent].scale = transform
            }) {}
        }
    }


    override fun onTick() {


    }

    fun stringScore(): String {
        return score.toString()
    }

    fun resetScore() {
        score = 0
    }
}
