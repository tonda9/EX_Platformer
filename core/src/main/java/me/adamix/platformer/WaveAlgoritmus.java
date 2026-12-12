package me.adamix.platformer;

import java.util.ArrayList;

public class WaveAlgoritmus {
    public final int VRSTVASIZE = 16;
public float learningRate = 0.1f;
public ArrayList<Neu> firstVrstva = new ArrayList<>();
public ArrayList<sixteenNeu> druhaVrstva = new ArrayList<>();
public ArrayList<Float> vahyPosledniho = new ArrayList<>();
public int vysledek;
public sixteenNeu finalNeuron = new sixteenNeu();

public WaveAlgoritmus(){
    create();
}

public void create(){
    for (int i = 0; i < VRSTVASIZE; i++) {
        Neu neu = new Neu();
        firstVrstva.add(neu);
    }
    for (int i = 0; i < VRSTVASIZE; i++) {
       sixteenNeu neu = new sixteenNeu();
        druhaVrstva.add(neu);
    }
    for (int i = 0; i < VRSTVASIZE; i++) {
        vahyPosledniho.add(0f);
    }
}

public int howMany(float hpHrace, float wave, float mnozstviAbilit){
        ArrayList<Float> vysledky1 = new ArrayList<>();
        for (Neu neu : firstVrstva) {
            vysledky1.add(neu.vypocet(hpHrace, mnozstviAbilit, wave));
        }
        ArrayList<Float> vysledky2 = new ArrayList<>();
    for (sixteenNeu neu : druhaVrstva) {
        vysledky2.add(neu.vypocet(vysledky1));
    }
    int vypocet = (int) Math.floor(finalNeuron.vypocet(vysledky2));
    return vypocet;
    }
}



class Neu {
    public float russianBias = 0f;
    public float vahaHpHrace = 0f;
    public float vahaMnozstviAbilit = 0f;
    public float vahaWaagh = 0f;

    public float vypocet(float hp, float mnozstviAbilit, float pocetRound){
        return hp * vahaHpHrace + mnozstviAbilit * vahaMnozstviAbilit + pocetRound* vahaWaagh + russianBias;
    }

}

class sixteenNeu {
    ArrayList<Float> vahy = new ArrayList<>();
    public float rusianBias = 0f;

    public sixteenNeu() {
        for (int i = 0; i < 16; i++) {
            vahy.add(0f);
        }
    }

    public float vypocet(ArrayList<Float> vysledky) {
        float f = 0;
        for (int i = 0; i < vysledky.size(); i++) {
            f += vysledky.get(i) * vahy.get(i);
        }
        f += rusianBias;
        return f;
    }
}


