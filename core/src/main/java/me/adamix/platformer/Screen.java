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
    public int hpBarVyska = 50;
    public int hpBarSirka = 100;
    ArrayList<Entity> listEnemyEntit;
    Hrac hrac;
    private Rectangle rectangle = new Rectangle();
    private Vector3 touchPos = new Vector3();
    ArrayList<Rectangle> list = new ArrayList<>();
    ArrayList<Rectangle>hpList = new ArrayList<>();

    public Screen(Hrac hrac, ArrayList<Entity> listEnemyEntit) {
        this.hrac = hrac;
        this.shapeRenderer = new ShapeRenderer();
        this.listEnemyEntit = listEnemyEntit;
    }

    public void render() {
        float startX = Gdx.graphics.getWidth() - squereSirka - spaceRight;
        float startY = Gdx.graphics.getHeight() - squareVyska;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);

        // render policek na abbility hrace
        for (int i = 0; i < hrac.unlockAbilities.size(); i++) {
            float y = startY - (squareVyska + spaceDown) * i;
            shapeRenderer.rect(startX, y, squereSirka, squareVyska);
            list.add(new Rectangle(startX, y, squereSirka, squareVyska));
        }
        float startX1 =  spaceRight;
        int i = 0;
        //System.out.println("listenemyentit = " + listEnemyEntit.size());

        // hp bar render
        for (Entity entity : listEnemyEntit) {
            System.out.println("hp enemy " + entity.hp);
            float y = startY - (squareVyska + (float) spaceDown ) * i;
            float hp = (float )entity.hp / 100;
            shapeRenderer.setColor(Color.WHITE);
            shapeRenderer.rect(startX1, y, hpBarSirka, hpBarVyska);
            shapeRenderer.setColor(Color.GREEN);
            hpList.add(new Rectangle(startX1, y, hpBarSirka, hpBarVyska));
            System.out.println("hp enemy " + hp);
            shapeRenderer.rect(startX1, y, hpBarSirka * hp, hpBarVyska);
            i++;
        }

       kontrolaStisku();

        list.clear();
        hpList.clear();
        shapeRenderer.end();

    }

    public void kontrolaStisku(){

        shapeRenderer.setColor(Color.GREEN);
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)){

            int x =Gdx.input.getX();
            int y = Gdx.graphics.getHeight()-  Gdx.input.getY();
            for (Rectangle rectangle1 : list) {
                if (rectangle1.contains(x, y)){
                    int i = list.indexOf(rectangle1);
                    hrac.activeAbilitie = hrac.unlockAbilities.get(i);
                }
            }

            for (Rectangle rectangle1 : hpList) {
                if (rectangle1.contains(x, y)){

                    int i = hpList.indexOf(rectangle1);
                    Entity entity = listEnemyEntit.get(i);
                    entity.zvyrazneni();
                }
            }

        }
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}
