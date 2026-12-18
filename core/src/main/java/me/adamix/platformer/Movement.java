package me.adamix.platformer;

import com.badlogic.gdx.Gdx;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class Movement {
    float squere_sirka;
    float squere_vyska;
    int WORLDSIZE;

    public HashMap<Str, Entity> map = new HashMap<>();
    public ArrayList<Str> listPoli = new ArrayList<>();

    public Movement(int WORLDSIZE){
        this.WORLDSIZE = WORLDSIZE;
        squere_sirka = 100;
        squere_vyska = 100;
        zapsaniCtvercu();
    }

    void zapsaniCtvercu(){
        for (float i = 0; i < WORLDSIZE * squere_vyska; i += squere_vyska) {
            for (float j = 0; j < WORLDSIZE * squere_sirka; j+= squere_sirka) {
                Str str = new Str();
                str.x = (int) Math.floor(j / squere_sirka);
                str.y = (int) Math.floor(i/ squere_vyska);
                listPoli.add(str);
                map.put(str, null);
            }
        }
        System.out.println(map.size());
    }

    public int zjisteniVzdalenosti(float positionX, float posotionY, float targetX, float targetY, boolean vypis){
        float dX = positionX - targetX;
        float dY = posotionY - targetY;
        int vzdalenost = (int) Math.ceil(Math.sqrt(dX * dX + dY * dY));
        if (vypis) {
              System.out.printf("vzdalenost je " + vzdalenost);
        }
        return vzdalenost;
    }
}

class Str {
    int x;
    int y;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Str str = (Str) o;
        return x == str.x && y == str.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
