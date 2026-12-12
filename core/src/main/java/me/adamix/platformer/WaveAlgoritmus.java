package me.adamix.platformer;

import java.util.ArrayList;
import java.util.Random;

public class WaveAlgoritmus {
    public final int VRSTVASIZE = 16;
    public float learningRate = 0.1f;
    public ArrayList<Neu> firstVrstva = new ArrayList<>();
    public ArrayList<sixteenNeu> druhaVrstva = new ArrayList<>();
    public ArrayList<Float> vahyPosledniho = new ArrayList<>();
    public int vysledek;

// ======================================
// A jsou vysledky s ReLu
// Z jsou vysledky bez ReLU
//=======================================

    public sixteenNeu finalNeuron = new sixteenNeu();
    ArrayList<Float> A_vysledky1 = new ArrayList<>();
    ArrayList<Float> A_vysledky2 = new ArrayList<>();
    ArrayList<Float> Z_vysledky1 = new ArrayList<>();
    ArrayList<Float> Z_vysledky2 = new ArrayList<>();

    public WaveAlgoritmus() {
        create();
    }

    public void create() {
        for (int i = 0; i < VRSTVASIZE; i++) {
            Neu neu = new Neu();
            firstVrstva.add(neu);
        }
        for (int i = 0; i < VRSTVASIZE; i++) {
            sixteenNeu neu = new sixteenNeu();
            druhaVrstva.add(neu);
        }
    }

    public int howMany(float hpHrace, float wave, float mnozstviAbilit) {
        A_vysledky1.clear();
        Z_vysledky1.clear();
        for (Neu neu : firstVrstva) {
            A_vysledky1.add(neu.vypocet(hpHrace, mnozstviAbilit, wave, false));
            Z_vysledky1.add(neu.vypocet(hpHrace, mnozstviAbilit, wave, true));
        }
        A_vysledky2.clear();
        Z_vysledky2.clear();
        for (sixteenNeu neu : druhaVrstva) {
            A_vysledky2.add(neu.vypocet(A_vysledky1, false));
            Z_vysledky2.add(neu.vypocet(A_vysledky1, true));

        }
        int vypocet = (int) Math.floor(finalNeuron.vypocet(A_vysledky2, true));
        return vypocet;
    }

    public void train(float hpHrace, float wave, float mnozstviAbilit, float ocekavani) {
        float finalniVysledek = finalNeuron.vypocet(A_vysledky2, true);
        float error = finalniVysledek - ocekavani;

        ArrayList<Float> delta2 = new ArrayList<>();
        for (int i = 0; i < VRSTVASIZE; i++) {
            float delta = error * finalNeuron.vahy.get(i);
            delta *= Z_vysledky2.get(i) > 0 ? 1f : 0f;
            delta2.add(delta);
        }

        ArrayList<Float> delta1 = new ArrayList<>();
        float eror = 0f;
        for (int i = 0; i < VRSTVASIZE; i++) {
            for (int j = 0; j < 16; j++) {

                eror += delta2.get(j)
                    * druhaVrstva.get(j).vahy.get(i);
            }
            float delta = error * (Z_vysledky1.get(i) > 0 ? 1f : 0f);
            delta1.add(delta);
        }
    // nastaveni output neuronu
        for (int i = 0; i < VRSTVASIZE; i++) {
            float gradient = A_vysledky2.get(i) * error;
            finalNeuron.vahy.set(i, finalNeuron.vahy.get(i) - learningRate * gradient);
        }
        finalNeuron.rusianBias -= learningRate * error;

 //      nastaveni druhe vrstvy
        for (int i = 0; i < VRSTVASIZE; i++) {
            sixteenNeu neu = druhaVrstva.get(i);
            for (int j = 0; j < VRSTVASIZE; j++) {
                float gradient = delta2.get(i) * A_vysledky1.get(j);
                neu.vahy.set(j, neu.vahy.get(i) - learningRate * gradient);
            }
            neu.rusianBias -= learningRate * delta2.get(i);
        }

        // nastaveni prvni vrstvy
        for (int i = 0; i < VRSTVASIZE; i++) {
            Neu neu = firstVrstva.get(i);
            float delta = delta1.get(i);
            neu.vahaHpHrace -= learningRate * delta * hpHrace;
            neu.vahaMnozstviAbilit -= learningRate * delta * mnozstviAbilit;
            neu.vahaWaagh -= learningRate * delta * wave;
            neu.russianBias -= learningRate * delta;
        }
    }
}


class Neu {
    public float russianBias = 0.1f;
    public float vahaHpHrace = 0.2f;
    public float vahaMnozstviAbilit = 0.1f;
    public float vahaWaagh = 0.3f;

    public float vypocet(float hp, float mnozstviAbilit, float pocetRound, boolean z) {
        if (z) {
            return (hp * vahaHpHrace + mnozstviAbilit * vahaMnozstviAbilit + pocetRound * vahaWaagh + russianBias);
        }
        return Math.max(0, (hp * vahaHpHrace + mnozstviAbilit * vahaMnozstviAbilit + pocetRound * vahaWaagh + russianBias));
    }

}

class sixteenNeu {
    ArrayList<Float> vahy = new ArrayList<>();
    public float rusianBias = 0f;
    Random random = new Random();

    public sixteenNeu() {
        for (int i = 0; i < 16; i++) {
            vahy.add(random.nextFloat());
        }
    }

    public float vypocet(ArrayList<Float> vysledky, boolean fina) {
        float f = 0;
        for (int i = 0; i < vysledky.size(); i++) {
            f += vysledky.get(i) * vahy.get(i);
        }
        f += rusianBias;
        if (fina) {
            return f;
        }
        return Math.max(0, f);
    }
}


