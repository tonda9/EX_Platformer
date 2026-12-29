package me.adamix.platformer.Attacks;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import me.adamix.platformer.*;


public class S1GA extends Abilities {

    public ShapeRenderer shapeRenderer = new ShapeRenderer();

    public S1GA(int damage, int range,  int MaxCooldown, SpriteBatch batch, Hrac hrac) {
        super(damage, range,  MaxCooldown, batch,hrac);
    }

    @Override
    public void drawRange(){
        Vector3 world = hrac.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
        int gridX = (int) Math.floor(world.x / hrac.squere_sirka);
        int gridY = (int) Math.floor(world.y / hrac.squere_vyska);
        //System.out.println("hrac movement = " + hrac.movement);
        hrac.shape.begin(ShapeRenderer.ShapeType.Filled);
        hrac.shape.setProjectionMatrix(hrac.camera.combined);

        int[][] smery = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        for (int[] ints : smery) {
            str str = new str();
            str.x = hrac.playerGridPositionX + ints[0];
            str.y = hrac.playerGridPositionY + ints[1];
            hrac.shape.setColor(Color.ORANGE);
            hrac.shape.rect(str.x* hrac.squere_sirka, str.y* hrac.squere_vyska, hrac.squere_sirka, hrac.squere_vyska);
        }

        if (hrac.movement.zjisteniVzdalenosti(hrac.playerGridPositionX, hrac.playerGridPositionY, gridX, gridY, false)<= range){
            hrac.shape.setColor(Color.RED);
            hrac.shape.rect(gridX* hrac.squere_sirka, gridY * hrac.squere_vyska, hrac.squere_sirka, hrac.squere_vyska);

        }
        hrac.shape.end();
    }

    @Override
    public void attack(int playerGridPositionX, int playerGridPositionY, str target){
        if (cooldown >0 ) return;
        int vzdalenost = hrac.movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, target.x, target.y, false);
        if (vzdalenost <= range) {
            Entity entity = hrac.movement.map.get(target);
            if (entity == null) {
                cooldown = MaxCooldown;
                return;
            }
            entity.hp -= damage;
            cooldown = MaxCooldown;
            hrac.afterAttack();
        }

    }
}
