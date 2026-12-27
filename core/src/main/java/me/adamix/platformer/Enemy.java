package me.adamix.platformer;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;

import java.util.ArrayList;
import java.util.HashMap;

public class Enemy extends Entity {
    public Hrac hrac;
    public int damage = 2;
    public int attackRange = 1;

    public Enemy(ShapeRenderer shape, float positionX, float positionY, int vyska, int sirka, World world, int WORLDSIZE, OrthographicCamera camera, Movement movement, Hrac hrac, SpriteBatch batch) {
        super(shape, positionX, positionY, vyska, sirka, world, WORLDSIZE, camera, movement, batch);
        this.hrac = hrac;
        speed = 150;
        MAXmuvement = 3;
        canPlay = false;
        spriteSheet = new Texture("enemy1.png");
        nacteniBaseAnimace();
    }

    @Override
    public void doIt() {
        aktualizacePozice();
        pohyb();
        drawCtverec();
        //gravitaceIg();
        animaceMovementu();
        //System.out.println("hp nepritele = " + hp);
        attack(attackRange, damage);
    }

    public void pohyb() {
        if (!canPlay) {
            // System.out.println("wtf sdspoifoijheyiqibk,jijoia ");
            return;
        }

        ArrayList<Str> cesta = A(playerGridPositionX, playerGridPositionY, hrac.playerGridPositionX, hrac.playerGridPositionY);
        if (cesta.size() <= 1) {
            canPlay = false;
            finishMove = true;
            // attack(attackRange, damage);
            return;
        }
        if (cesta.size() <= MAXmuvement && !moving) {
            cesta.removeLast();
            Str str = cesta.getLast();
            // System.out.println("ds");
            targetX = str.x * squere_sirka + squere_sirka / 2f;
            targetY = str.y * squere_vyska + squere_vyska / 2f;
            movement.map.put(str, this);

        } else if (!moving) {
            System.out.println("uvu");
            Str str = cesta.get(MAXmuvement - 1);
            targetX = str.x * squere_sirka + squere_sirka / 2f;
            targetY = str.y * squere_vyska + squere_vyska / 2f;
            movement.map.put(str, this);
        }
        //ty 2 if dole jsou zbytecne takze smazat kdyby se lagovala hra 01000111 01100111
        if (POmocPLSnezvladamTo < cesta.size() - 1) {
            POmocPLSnezvladamTo++;
        } else {
            POmocPLSnezvladamTo = 0;
        }
        if (!moving) {
        Str str = new Str();
        str.x = playerGridPositionX;
        str.y = playerGridPositionY;
        movement.map.put(str, null);
        }
        moving = true;
    }

    public ArrayList<Str> A(int ActualgridX, int ActualGridY, int targetGridX, int targetGridy) {

        ArrayList<Str> finalSouradnice = new ArrayList<>();
        ArrayList<Str> visited = new ArrayList<>();
        HashMap<Str, Integer> mapa = new HashMap<>();
        Str start = new Str();
        start.x = ActualgridX;
        start.y = ActualGridY;
        mapa.put(start, 0);
        Str previos = start;

        while (ActualgridX != targetGridX || ActualGridY != targetGridy) {
            ArrayList<Integer> ceny = new ArrayList<>();
            ArrayList<Str> pozice = new ArrayList<>();
            int[][] smery = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

            for (int[] ints : smery) {
                Str str = new Str();
                str.x = ActualgridX + ints[0];
                str.y = ActualGridY + ints[1];
                if (movement.map.containsKey(str)) {
                    if (!visited.contains(str)) {
                        if (movement.map.get(str) == null || movement.map.get(str).equals(hrac)) {
                            ceny.add(hCalculate(str.x, str.y, targetGridX, targetGridy) + mapa.get(previos) + 1);
                            pozice.add(str);
                            mapa.put(str, mapa.get(previos) + 1);
                        }
                    }
                }
            }
            int index = 0;

            for (int i = 1; i < ceny.size(); i++) {
                if (ceny.get(index) > ceny.get(i)) {
                    index = i;
                }
            }
            if (pozice.isEmpty()) {
                return new ArrayList<>();
            }

            finalSouradnice.add(pozice.get(index));
            visited.add(pozice.get(index));

            ActualgridX = pozice.get(index).x;
            ActualGridY = pozice.get(index).y;
            previos = pozice.get(index);
        }
        return finalSouradnice;
    }

    public void attack(int vzdalenostProAttack, int dammage) {
        shapeRenderer.setProjectionMatrix(camera.combined);
        if (finishMove) {
            int vzdalenostostOdHrace = movement.zjisteniVzdalenosti(playerGridPositionX, playerGridPositionY, hrac.playerGridPositionX, hrac.playerGridPositionY, false);
            System.out.println("vzdalenost je " + vzdalenostostOdHrace);
            finishMove = false;
            canPlay = false;
            if (vzdalenostostOdHrace == vzdalenostProAttack) {
                hrac.hp -= dammage;
                int[][] smery = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
                for (int[] ints : smery) {
                    Str str = new Str();
                    str.x = playerGridPositionX + ints[0];
                    str.y = playerGridPositionY + ints[1];
                    if (movement.map.get(str) != null) {
                        if (movement.map.get(str).equals(hrac)) {
                            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                            shapeRenderer.setColor(0.99f, 0.0f, 0.0f, 1f);
                            shapeRenderer.rect(str.x * squere_sirka, str.y * squere_vyska, squere_sirka, squere_vyska);
                            shapeRenderer.end();

                        }
                    }
                }
            }
        }
    }
}

