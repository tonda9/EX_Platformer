package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;

import java.util.ArrayList;

public class Screen {

    private ShapeRenderer shapeRenderer;
    public int squareVyska = 100;
    public int squereSirka = 200;
    public int spaceDown = 20;
    public int spaceRight = 30;
    public int MAXabilITICOuNT = 20;

    Hrac hrac;
    private Rectangle rectangle = new Rectangle();
    private Vector3 touchPos = new Vector3();
    ArrayList<Rectangle> list = new ArrayList<>();

    public Screen(Hrac hrac) {
        this.hrac = hrac;
        this.shapeRenderer = new ShapeRenderer();
    }

    public void render() {
        float startX = Gdx.graphics.getWidth() - squereSirka - spaceRight;
        float startY = Gdx.graphics.getHeight() - squareVyska;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);

        for (int i = 0; i < hrac.unlockAbilities.size(); i++) {
            float y = startY - (squareVyska + spaceDown) * i;
            shapeRenderer.rect(startX, y, squereSirka, squareVyska);
            list.add(new Rectangle(startX, y, squereSirka, squareVyska));
        }
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)){
            int x =Gdx.input.getX();
            int y = Gdx.graphics.getHeight()-  Gdx.input.getY();
            for (Rectangle rectangle1 : list) {
                if (rectangle1.contains(x, y)){
                    int i = list.indexOf(rectangle1);
                    hrac.activeAbilitie = hrac.unlockAbilities.get(i);
                }
            }
        }

        shapeRenderer.end();
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}
