package cz.appwizards.memogame.systems.animation

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.math.Interpolation
import com.github.quillraven.fleks.Entity
import com.github.quillraven.fleks.IteratingSystem
import com.github.quillraven.fleks.World.Companion.family
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.animation.BounceCardAnimationComponent
import cz.appwizards.memogame.component.animation.FlipAnimationComponent
import cz.appwizards.memogame.component.area.CircleComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent

val bounceCardAnimations =
    family {
        all(BounceCardAnimationComponent)
    }

class BounceCardAnimationSystem : IteratingSystem(family = bounceCardAnimations) {

    override fun onTickEntity(entity: Entity) {
        val bounce = entity[BounceCardAnimationComponent]
        val delta = Gdx.graphics.deltaTime

        if (bounce.delay > 0f) {
            bounce.delay -= delta
            return // animace zatím nezačíná, čekáme na delay
        }

        bounce.value += delta
        val progress = (bounce.value / bounce.duration).coerceIn(0f, 1f)

        val interpolated = Interpolation.bounce.apply(bounce.start, bounce.end, progress)
        bounce.transform(interpolated)
        println("Progress: $progress")

        if (progress >= 1f) {
            entity.configure {
                if (!bounce.reversed) {
                    bounce.reversed = true

                    val temp = bounce.start
                    bounce.start = bounce.end
                    bounce.end = temp

                    bounce.value = 0f
                    bounce.delay = 0f  // reset delay i pro reverzi (pokud chceš)
                } else {
                    bounce.onAnimationEnd()
                    it -= BounceCardAnimationComponent
                }
            }
        }
    }


}
