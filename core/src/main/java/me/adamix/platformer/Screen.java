package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;

public class Screen {

    private ShapeRenderer shapeRenderer;
    public int squareVyska = 100;
    public int squereSirka = 200;
    public int spaceDown = 20;
    public int spaceRight = 30;
    public int MAXabilITICOuNT = 20;

    Hrac hrac;
    private Rectangle bounds = new Rectangle();
    private Vector3 touchPos = new Vector3();

    public Screen(Hrac hrac) {
        this.hrac = hrac;
        this.shapeRenderer = new ShapeRenderer();
    }

    public void render() {
        float x = Gdx.graphics.getWidth() - squereSirka - spaceRight;
        float startY = Gdx.graphics.getHeight() - squareVyska;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);

        for (int i = 0; i < hrac.unlockAbilities.size(); i++) {
            float y = startY - (squareVyska + spaceDown) * i;
            shapeRenderer.rect(x, y, squereSirka, squareVyska);
        }

        shapeRenderer.end();
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}
