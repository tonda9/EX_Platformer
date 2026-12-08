package me.adamix.platformer;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;

public class Enemy extends Entity {
    public Hrac hrac;

    public Enemy(ShapeRenderer shape, float positionX, float positionY, int vyska, int sirka, World world, int WORLDSIZE, Camera camera, Movement movement, Hrac hrac) {
        super(shape, positionX, positionY, vyska, sirka, world, WORLDSIZE, camera, movement);
        this.hrac = hrac;
        speed = 150;
        MAXmuvement = 2;
       // pohyb();
       // canPlay = true;

    }
    @Override
    public void doIt() {
        aktualizacePozice();
        pohyb(hrac.playerGridPositionX, hrac.playerGridPositionY);
        drawCtverec();
        //gravitaceIg();
        //animaceMovementu();
    }

    /*
    public void pohyb(){
        int targetGridX = (int) (hrac.positionX / squere_sirka);
        int targetGridY = (int) (hrac.positionY / squere_vyska);
        Str str1 = new Str();
        str1.x = playerGridPositionX;
        str1.y = playerGridPositionY;
        Str str= new Str();
        str.x = targetGridX;
        str.y = targetGridY;
        while (movement.map.get(str) != null){
            int PlusX = movement.zjisteniVzdalenosti(hrac.playerGridPositionX, hrac.playerGridPositionY, targetGridX +1, targetGridY, false);
            int MinusX = movement.zjisteniVzdalenosti(hrac.playerGridPositionX, hrac.playerGridPositionY, targetGridX  -1, targetGridY, false);
            int PlusY = movement.zjisteniVzdalenosti(hrac.playerGridPositionX, hrac.playerGridPositionY, targetGridX  , targetGridY+1, false);
            int minusY = movement.zjisteniVzdalenosti(hrac.playerGridPositionX, hrac.playerGridPositionY, targetGridX , targetGridY-1, false);
           if (PlusX < MinusX){
               targetGridX++;
               str.x++;
           }else if (PlusX > MinusX){
               targetGridX --;
               str.x--;
           }
            if (PlusY < minusY){
                targetGridY++;
                str.y++;
            }else if (PlusY > minusY){
                targetGridY --;
                str.y--;
            }
        }

        int celkova_vzdalenost=  movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, targetGridX, targetGridY, false);
        if (celkova_vzdalenost < 2){
            return;
        }
        if (celkova_vzdalenost <= MAXmuvement && canPlay){
            targetX = targetGridX* squere_sirka + squere_sirka /2;
            targetY = targetGridY * squere_vyska + squere_vyska / 2f;
            movement.map.put(str1, null);
            moving = true;
            movement.map.put(str, this);
            //System.out.println("idl snad ne nul"+ movement.map.get(str));

        }else if (canPlay){
            //System.out.println("DSAD");
            targetX = Math.abs(MAXmuvement - targetGridX)* squere_sirka + squere_sirka /2;
            targetY = (targetGridY - MAXmuvement) * squere_vyska + squere_vyska / 2f;
            str.x = (int) targetX / squere_sirka;
            str.y = (int) (targetY / squere_vyska);

            moving = true;
            movement.map.put(str, this);
            movement.map.put(str1, null);
           // System.out.println("na str1 je "+ str1);
            //System.out.println("a to je na " + str1.x +  str1.y);
            canPlay =false;
        }
    }

     */
}
