package me.adamix.platformer;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.physics.box2d.World;

import java.util.ArrayList;
import java.util.Random;

public class GameplayCore {
    public Movement movement;
    public World world;
    public OrthographicCamera camera;
    public final int WORLDSIZE;
    public Random random = new Random();
    public ShapeRenderer shape;
    public Hrac hrac;
    ArrayList<Entity> listEnemyEntit;
    public boolean alreadyGet = false;
    public boolean gameEnd = false;
    public int waaaaght = 1;
    public int enemyBudget = 30;
    public WaveAlgoritmus waveAlgoritmus = new WaveAlgoritmus();
    public Screen screen;
    public SpriteBatch batch;

    public GameplayCore(ShapeRenderer shape, Movement movement, World world, OrthographicCamera camera, int WORLDSIZE) {
        this.movement = movement;
        this.world = world;
        this.camera = camera;
        this.WORLDSIZE = WORLDSIZE;
        this.shape = shape;
        create();
    }

    private void create() {
         listEnemyEntit = new ArrayList<>();
         batch = new SpriteBatch();
        hrac = new Hrac(shape, 500, 500, 50, 50, world, WORLDSIZE, camera, movement,batch);
        enemySpawn();
        screen = new Screen(hrac, listEnemyEntit,batch);

    }

    public void turn() {
        int idk = 0;
        if (!hrac.canPlay && !alreadyGet) {
            for (int i = 0; i < listEnemyEntit.size(); i++) {
                Entity entity = listEnemyEntit.get(i);
                entity.canPlay = true;
            }
            alreadyGet = true;
        }
        for (int i = 0; i < listEnemyEntit.size(); i++) {
            Entity entity = listEnemyEntit.get(i);
            if (!entity.canPlay) idk++;
            //System.out.println("can play = " + entity.canPlay);
        }
        // zacatek noveho kola
        if (idk == listEnemyEntit.size() && alreadyGet) {
            // System.out.println("sahdjkhdajhd");
            hrac.canPlay = true;
            alreadyGet = false;
            for (Abilities abilities : hrac.listSchopnosti) {
                if (abilities.cooldown > 0) {
                    abilities.cooldown--;
                }
            }
        }
    }


    public void doIt() {
        if (listEnemyEntit.isEmpty()) {
            spawnNowWave();
        }
        turn();

        hrac.doIt();

        hpCheck();
        listEnemyEntit.forEach(Entity::doIt);
        screen.render();
    }

    public void spawnNowWave(){
        enemyBudget = Math.max(1, Math.min(20, Math.round((2 + 0.7f * waaaaght) * (0.5f + 0.6f * hrac.hp / 100f))));
        if (waaaaght != 1){
            waveAlgoritmus.train((float) hrac.hp / 100, waaaaght,hrac.listSchopnosti.size(), enemyBudget);
        }
        enemyBudget = waveAlgoritmus.howMany((float) hrac.hp / 100, waaaaght / 100f, hrac.listSchopnosti.size()/20f);
        enemySpawn();
        waaaaght++;
    }

    public void enemySpawn() {
        for (int i = 0; i < enemyBudget; i++) {
            int rawGridX = random.nextInt(-7 + hrac.playerGridPositionX, 7 + hrac.playerGridPositionX);
            int rawGridY = random.nextInt(-7 + hrac.playerGridPositionY, 7 + hrac.playerGridPositionY);
        int GridX = (int) ((rawGridX * movement.squere_sirka) + movement.squere_sirka / 2);
        int GridY = (int) ((rawGridY * movement.squere_vyska) + movement.squere_vyska / 2);
        Str str1 = new Str();
        str1.x = rawGridX;
        str1.y = rawGridY;
        Str str = new Str();
        str.x = GridX;
        str.y = GridY;
            System.out.println(movement.map.get(str));
        if (movement.map.get(str1) != null || !movement.map.containsKey(str1)){
            i--;
        }else {
            Enemy enemy = new Enemy(shape, GridX, GridY, 100, 100, world, WORLDSIZE, camera, movement, hrac, batch);
            movement.map.put(str1, enemy);
            listEnemyEntit.add(enemy);
        }
        }
    }

    public void hpCheck() {
        if (hrac.hp <= 0) {
            gameEnd = true;
        }
        for (int i = 0; i < listEnemyEntit.size(); i++) {
            Entity entity = listEnemyEntit.get(i);
            if (entity.hp <= 0) {
                listEnemyEntit.remove(entity);
                Str str = new Str();
                str.x = entity.playerGridPositionX;
                str.y = entity.playerGridPositionY;
                movement.map.put(str, null);
            }
        }
    }

    public void dispose(){
        waveAlgoritmus.saveVahy();
        screen.dispose();
        batch.dispose();
    }
}
