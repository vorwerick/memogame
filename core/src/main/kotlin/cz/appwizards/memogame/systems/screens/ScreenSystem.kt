package cz.appwizards.memogame.systems.screens

import com.github.quillraven.fleks.Entity
import com.github.quillraven.fleks.IteratingSystem
import com.github.quillraven.fleks.World.Companion.family
import cz.appwizards.memogame.component.ScreenComponent

class ScreenSystem : IteratingSystem(family = family { all(ScreenComponent) }) {

    val screens = mutableMapOf<String, Boolean>()
    var currentScreen: Int? = null


    override fun onTickEntity(entity: Entity) {
        if(entity.id != currentScreen) return
        updateScreen(entity)
    }

    private fun updateScreen(entity: Entity) {

    }
}
