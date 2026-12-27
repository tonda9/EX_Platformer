package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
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
    public int hpBarVyska = 70;
    public int hpBarSirka = 100;
    ArrayList<Entity> listEnemyEntit;
    Hrac hrac;
    private Rectangle rectangle = new Rectangle();
    private Vector3 touchPos = new Vector3();
    ArrayList<Rectangle> list = new ArrayList<>();
    ArrayList<Rectangle>hpList = new ArrayList<>();
    private static final float MENU_PODIL_SIRKY = 200f / 1920f;
    SpriteBatch batch ;
    Texture abilitiesMenu ;

    public Screen(Hrac hrac, ArrayList<Entity> listEnemyEntit) {
        this.hrac = hrac;
        this.shapeRenderer = new ShapeRenderer();
        this.listEnemyEntit = listEnemyEntit;
        this.batch = new SpriteBatch();
        crate();
    }

    public void crate(){
        abilitiesMenu = new Texture(Gdx.files.internal("utokyMenu.png"));
    }

    public void render() {
        float startY = Gdx.graphics.getHeight() - squareVyska;

        abilitiesBarDraw();

        float startX =  spaceRight;
        int i = 0;
        // hp bar render
        for (Entity entity : listEnemyEntit) {
            //System.out.println("hp enemy " + entity.hp);
            float y = startY - (squareVyska + (float) spaceDown ) * i;
            float hp = (float )entity.hp / 100;
            shapeRenderer.setColor(Color.WHITE);
            shapeRenderer.rect(startX, y, hpBarSirka, hpBarVyska);
            shapeRenderer.setColor(Color.GREEN);
            hpList.add(new Rectangle(startX, y, hpBarSirka, hpBarVyska));
           // System.out.println("hp enemy " + hp);
            shapeRenderer.rect(startX, y, hpBarSirka * hp, hpBarVyska);
            i++;
        }
        int playerBarHpD = 50;
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect((float)Gdx.graphics.getWidth() /2 - 100 , playerBarHpD, 200, 50);
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.rect((float)Gdx.graphics.getWidth() /2 - 100 , playerBarHpD, Math.max(0,(float)hrac.hp / 100 * 200), 50);

       kontrolaStisku();

        list.clear();
        hpList.clear();
        shapeRenderer.end();

    }

    public void abilitiesBarDraw() {
        float sirka = Gdx.graphics.getWidth();
        float vyska = Gdx.graphics.getHeight();
        float menuSirka = sirka * MENU_PODIL_SIRKY;
        float menuX = sirka - menuSirka;
        batch.begin();
        batch.draw(abilitiesMenu, menuX, 0, menuSirka, vyska);
        batch.end();

        float sirkaUtoku = 220 * menuSirka / 350f;
        float vyskaUtoku = 100 * vyska / 1080f;
        float mezeraMeziUtoky = 64 * vyska / 1080f;
        float odsazeniZleva = 64 * menuSirka / 350f;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);

        for (int i = 0; i < hrac.unlockAbilities.size(); i++) {
            float x = menuX + odsazeniZleva;
            float y = Gdx.graphics.getHeight() - vyskaUtoku - (vyskaUtoku + mezeraMeziUtoky) * i;
            shapeRenderer.rect(x, y, sirkaUtoku, vyskaUtoku);
            list.add(new Rectangle(x, y, sirkaUtoku, vyskaUtoku));
        }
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
