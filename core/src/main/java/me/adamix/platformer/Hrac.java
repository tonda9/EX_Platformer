package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import me.adamix.platformer.Attacks.S1GA;

import java.util.ArrayList;

public class Hrac extends Entity{
    public ArrayList<Abilities> listSchopnosti;
    public ArrayList<Abilities> unlockAbilities;
    public Abilities activeAbilitie;

    public str actualMouseGrid;


    public Hrac(ShapeRenderer shape, float positionX, float positionY, int vyska, int sirka, World world, int WORLDSIZE, OrthographicCamera camera, Movement movement, SpriteBatch batch) {
        super(shape, positionX, positionY, vyska, sirka, world, WORLDSIZE, camera, movement, batch);
        MAXmuvement = 3;
        canPlay = true;
        listSchopnosti = new ArrayList<>();
        unlockAbilities = new ArrayList<>();

        creat();
    }

    public void creat(){
        listSchopnosti.add(new S1GA(50, 1, 1, batch,this));
        //listSchopnosti.add(new Abilities(100,8,1, batch, this));
        //TODO tohle odstranit potom
        unlockAbilities = listSchopnosti;
       spriteSheet = new Texture("KV_animated.png");
        nacteniBaseAnimace();
        actualMouseGrid = new str();

    }

     str zmacknutiMysi(){
        Vector3 world = camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
         int gridX = (int) Math.floor(world.x / squere_sirka);
         int gridY = (int) Math.floor(world.y / squere_vyska);
         actualMouseGrid.x = gridX;
         actualMouseGrid.y = gridY;
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            str str = new str();
            str.x = gridX;
            str.y = gridY;
            return str;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.M)){
            activeAbilitie = null;
            System.out.println("ds");
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)){
            canPlay = false;
        }
        return null;
    }

    void playerLoop(){
        if (!canPlay) return;
        str str = zmacknutiMysi();
        System.out.println("ActiveAbillities = " + activeAbilitie);

        if (activeAbilitie == null){
            if (str == null) {
                finishMove = false;
                zvyrazneniCtvercu(MAXmuvement, Color.BLUE);
                return;
            }
            if (!moving) {
                pohyb(str.x, str.y);
                return;
            }
        }
        if (str == null) {
            activeAbilitie.drawRange();
            finishMove = true;
            return;
        }
        activeAbilitie.attack(playerGridPositionX, playerGridPositionY,str);
    }

    @Override
    public void doIt(){
        aktualizacePozice();
        zvyrazneniCtvercu(MAXmuvement, Color.BLUE);
        playerLoop();
        drawCtverec();
        //gravitaceIg();
        camera.position.set(positionX, positionY, 0);
        camera.update();
        animaceMovementu();
    }


    void zvyrazneniCtvercu(int velikostVykresleniemrizky, Color color){
        shapeRenderer.setProjectionMatrix(camera.combined);
        for (int i = 0; i < movement.listPoli.size(); i++) {
            str str = movement.listPoli.get(i);
            if (movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, str.x,  str.y, false) <= velikostVykresleniemrizky && !moving && canPlay){
                shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                shapeRenderer.setColor(color);
                shapeRenderer.rect(str.x * squere_sirka, str.y  * squere_vyska, squere_sirka , squere_vyska);
                //shapeRenderer.setColor(Color.RED);
               // shapeRenderer.rect(actualMouseGrid.x * squere_sirka, actualMouseGrid.y * squere_vyska, squere_sirka,squere_vyska);
                shapeRenderer.end();
            }
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            shapeRenderer.setColor(Color.BLACK);
            shapeRenderer.rect(str.x * squere_sirka, str.y  * squere_vyska, squere_sirka , squere_vyska);
            shapeRenderer.end();
           /* if (movement.map.get(str) != null){
                if (movement.map.get(str).equals(this)){
                    shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                    shapeRenderer.setColor(0f, 1f, 0f, 0.1f);
                    shapeRenderer.rect(str.x * squere_sirka, str.y  * squere_vyska, squere_sirka , squere_vyska);
                    shapeRenderer.end();
                }
            }
            */
        }
    }


    public void pohyb(int gridX, int gridY) {
        str str = new str();
        str.x = playerGridPositionX;
        str.y = playerGridPositionY;
        str str1 = new str();
        str1.x = gridX;
        str1.y = gridY;
        if (!movement.map.containsKey(str1)) return;
        System.out.println(movement.map.get(str1));
        if (movement.map.get(str1) != null){
            return;
        }

        Vector3 mouse = new Vector3(
            (gridX * squere_sirka + squere_sirka /2f) ,
            gridY * squere_vyska + squere_vyska / 2f,
            0
        );

        int celkova_vzdalenost=  movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, gridX, gridY, false);
        if (celkova_vzdalenost <= MAXmuvement && canPlay){
            targetX = mouse.x;
            targetY = mouse.y;
            moving = true;
            movement.map.put(str1, this);
            movement.map.put(str, null);
        }
    }

    // je lepsi davat moznost utocit u plosnych utoku i do boku a ma byt normalni utok schopen zasahnout jen do + a nebo je lepsi aby mohl zasahnout i [1,1] atd, idk vyresim pozdeji
    // zatim to bude jen do + ono to aby ale nemuselo byt tezke fixnout tam mi vlastne staci upravit vlastne cely szstem takze kaslu na to
    public void atack(Abilities active, str Target){
        if (!finishMove) return;
        // TODO: neefektivni asi lagy idk
        if (active.plosnyDamage && movement.zjisteniVzdalenosti(Target.x, Target.y, playerGridPositionX, playerGridPositionY, false) <= active.range){
            for (var polozka : movement.map.entrySet()) {
                str key = polozka.getKey();
                Entity entity = polozka.getValue();
                int vzdalenost = movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, key.x, key.y, false);
                if (entity != null){
                    if (vzdalenost <= active.range && !entity.equals(this)){
                        entity.hp -= active.damage;
                    }
                }

            }
            afterAttack();
            return;
        }
        if (active.cooldown > 0){
            afterAttack();
            return;
        }
        int vzdalenost = movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, Target.x, Target.y, false);
        if (vzdalenost <= active.range) {
            Entity entity = movement.map.get(Target);
            if (entity == null) {
               afterAttack();
                active.cooldown = active.MaxCooldown;
                return;
            }
            entity.hp -= active.damage;
            active.cooldown = active.MaxCooldown;
            afterAttack();
        }
    }

    public void afterAttack(){
        finishMove = false;
        canPlay = false;
        activeAbilitie = null;
    }
}


