package cz.appwizards.memogame.resources

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter

class FontResource {

    var mainFont: BitmapFont? = null

    fun load() {
        val generator = FreeTypeFontGenerator(Gdx.files.internal("font/Boogaloo-Regular.ttf"))
        val parameter = FreeTypeFontParameter()
        parameter.size = 48
        parameter.color = Color.WHITE


// Nastavení černého obrysu (outline)
        parameter.borderWidth = 2f
        parameter.borderColor = Color.BLACK


// Volitelně: filtrování pro ostré nebo jemné hrany
        parameter.minFilter = Texture.TextureFilter.Linear
        parameter.magFilter = Texture.TextureFilter.Linear

        mainFont = generator.generateFont(parameter)

        generator.dispose()
    }
}
