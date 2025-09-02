package cz.appwizards.memogame.systems.renderer

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.GlyphLayout
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.github.quillraven.fleks.IntervalSystem
import com.github.quillraven.fleks.World.Companion.inject
import cz.appwizards.memogame.component.CardComponent
import cz.appwizards.memogame.component.area.PositionComponent
import cz.appwizards.memogame.component.area.RectangleComponent
import cz.appwizards.memogame.component.button.ButtonComponent
import cz.appwizards.memogame.component.button.TextLabelComponent
import cz.appwizards.memogame.resources.FontResource

class ScoreRendererSystem(
    val shapeRenderer: ShapeRenderer = inject(),
    val spriteBatch: SpriteBatch = inject(),
    val fontResource: FontResource = inject()
) :
    IntervalSystem() {


    override fun onTick() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled)
        shapeRenderer.color = Color.BLACK


        val buttons = world.family { all(ButtonComponent, PositionComponent).none(CardComponent) }
        buttons.forEach { button ->
            val x = button[PositionComponent].x
            val y = button[PositionComponent].y
            val width = button[RectangleComponent].width
            val height = button[RectangleComponent].height
            shapeRenderer.rect(x, y, width, height)
        }

        shapeRenderer.color = Color.WHITE


        shapeRenderer.end()


        val texts =
            world.family { all(TextLabelComponent, PositionComponent) }


        spriteBatch.begin()
        spriteBatch.color = Color.WHITE

        texts.forEach { text ->

            fontResource.mainFont?.data?.setScale(text[TextLabelComponent].scale)
            val glyph = GlyphLayout(
                fontResource.mainFont,
                "${text[TextLabelComponent].title} " + text[TextLabelComponent].valueProvider.invoke(),
            )
            fontResource.mainFont!!.draw(
                spriteBatch,
                glyph,
                text[PositionComponent].x - glyph.width / 2f,
                text[PositionComponent].y + glyph.height / 2f
            )
            fontResource.mainFont?.data?.setScale(1f)
        }
        spriteBatch.end()


    }
}
