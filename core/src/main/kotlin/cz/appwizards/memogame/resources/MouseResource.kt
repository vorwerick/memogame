package cz.appwizards.memogame.resources

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.math.Vector2

fun mouse() = Vector2(Gdx.input.x.toFloat(), Gdx.graphics.height - Gdx.input.y.toFloat())

