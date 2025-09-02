package cz.appwizards.memogame.systems.animation

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.math.Interpolation
import com.github.quillraven.fleks.Entity
import com.github.quillraven.fleks.IteratingSystem
import com.github.quillraven.fleks.World.Companion.family
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.animation.FlipAnimationComponent
import cz.appwizards.memogame.component.area.CircleComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent

val flipCardAnimations =
    family { all(FlipAnimationComponent, PositionComponent, CardComponent).any(RectangleComponent, CircleComponent) }

class FlipCardAnimationSystem : IteratingSystem(family = flipCardAnimations) {

    override fun onTickEntity(entity: Entity) {
        val flip = entity[FlipAnimationComponent]
        val delta = Gdx.graphics.deltaTime

        if (flip.delay > 0f) {
            flip.delay -= delta
            return // animace zatím nezačíná, čekáme na delay
        }

        // Pokud delay uplynulo, animace běží
        flip.value += delta
        val progress = (flip.value / flip.duration).coerceIn(0f, 1f)

        val interpolated = Interpolation.linear.apply(flip.start, flip.end, progress)
        flip.transform(interpolated, flip.reversed)

        if (progress >= 1f) {
            entity.configure {
                if (!flip.reversed) {
                    flip.reversed = true

                    val temp = flip.start
                    flip.start = flip.end
                    flip.end = temp

                    flip.value = 0f
                    flip.delay = 0f  // reset delay i pro reverzi (pokud chceš)
                } else {
                    it -= FlipAnimationComponent
                }
            }
        }
    }


}
