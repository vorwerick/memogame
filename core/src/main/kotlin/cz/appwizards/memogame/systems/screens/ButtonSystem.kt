package cz.appwizards.memogame.systems.screens

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input
import com.badlogic.gdx.math.Rectangle
import com.github.quillraven.fleks.Entity
import com.github.quillraven.fleks.IteratingSystem
import com.github.quillraven.fleks.World.Companion.family
import cz.appwizards.memogame.component.button.ButtonComponent
import cz.appwizards.memogame.component.area.CircleComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent
import cz.appwizards.memogame.component.button.DisabledButtonTag
import cz.appwizards.memogame.resources.mouse

val buttonFamily = family { all(ButtonComponent, PositionComponent).any(RectangleComponent, CircleComponent) }

class ButtonSystem : IteratingSystem(family = buttonFamily) {




    override fun onTickEntity(entity: Entity) {
        handleMouseInput(entity)
        handleTouchInput(entity)
    }

    private fun handleTouchInput(entity: Entity) {
        if (entity.has(DisabledButtonTag)) return
        val mouse = mouse()
        val rect = Rectangle(
            entity[PositionComponent].x,
            entity[PositionComponent].y,
            entity[RectangleComponent].width,
            entity[RectangleComponent].height
        )
        if (rect.contains(mouse.x, mouse.y)) {
            if (Gdx.input.justTouched()) {
                entity[ButtonComponent].onClick(world, Unit)
            }
        }
    }

    private fun handleMouseInput(entity: Entity) {
        if (entity.has(DisabledButtonTag)) return

        val mouse = mouse()

        val rect = Rectangle(
            entity[PositionComponent].x,
            entity[PositionComponent].y,
            entity[RectangleComponent].width,
            entity[RectangleComponent].height
        )
        if (rect.contains(mouse.x, mouse.y)) {
            if (!entity[ButtonComponent].hovered) {
                entity[ButtonComponent].onEntered(world, Unit)
            }

            if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                entity[ButtonComponent].onClick(world, Unit)
            }
            entity[ButtonComponent].hovered = true
        } else {
            if (entity[ButtonComponent].hovered) {
                entity[ButtonComponent].onLeft(world, Unit)
            }
            entity[ButtonComponent].hovered = false
        }
    }
}
