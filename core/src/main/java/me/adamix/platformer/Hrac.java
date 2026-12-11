package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.IntIntMap;

import java.util.HashMap;

public class Hrac extends Entity{

    public Hrac(ShapeRenderer shape, float positionX, float positionY, int vyska, int sirka, World world, int WORLDSIZE, Camera camera, Movement movement) {
        super(shape, positionX, positionY, vyska, sirka, world, WORLDSIZE, camera, movement);
        MAXmuvement = 3;
        canPlay = true;
    }
    void zmacknutiMysi(){
        if (!canPlay) return;
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.graphics.getHeight() - Gdx.input.getY();
            int gridX = mouseX / squere_sirka;
            int gridY = mouseY / squere_vyska;
            if (!moving) {
                pohyb(gridX, gridY);
            }
        }
    }

    @Override
    public void doIt(){
        aktualizacePozice();
        zvyrazneniCtvercu();
        drawCtverec();
        //gravitaceIg();
        zmacknutiMysi();
        animaceMovementu();
        System.out.println("hracovy hp  "+ hp);
    }

    void zvyrazneniCtvercu(){
        for (int i = 0; i < movement.listPoli.size(); i++) {
            Str str = movement.listPoli.get(i);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            shapeRenderer.setColor(Color.BLACK);
            shapeRenderer.rect(str.x * squere_sirka, str.y  * squere_vyska, squere_sirka , squere_vyska);
            shapeRenderer.end();
            if (movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, str.x,  str.y, false) <= MAXmuvement && !moving){
                shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                shapeRenderer.setColor(0.65f, 0.35f, 0.95f, 0.05f);
                shapeRenderer.rect(str.x * squere_sirka, str.y  * squere_vyska, squere_sirka , squere_vyska);
                shapeRenderer.end();
            }
            if (movement.map.get(str) != null){
                if (movement.map.get(str).equals(this)){
                    shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                    shapeRenderer.setColor(0f, 1f, 0f, 0.1f);
                    shapeRenderer.rect(str.x * squere_sirka, str.y  * squere_vyska, squere_sirka , squere_vyska);
                    shapeRenderer.end();
                }
            }

        }
    }


    public void pohyb(int gridX, int gridY) {
        Str str = new Str();
        str.x = playerGridPositionX;
        str.y = playerGridPositionY;
        Str str1 = new Str();
        str1.x = gridX;
        str1.y = gridY;
        System.out.println(movement.map.get(str1));
        if (movement.map.get(str1) != null){
            return;
        }


        Vector3 mouse = new Vector3(
            (gridX * squere_sirka + squere_sirka /2f) ,
            gridY * squere_vyska + squere_vyska / 2f,
            0
        );

        int celkova_vzdalenost=  movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, gridX, gridY, true);
        if (celkova_vzdalenost <= MAXmuvement && canPlay){
            targetX = mouse.x;
            targetY = mouse.y;
            moving = true;
            movement.map.put(str1, this);
            movement.map.put(str, null);
        }
    }

}
