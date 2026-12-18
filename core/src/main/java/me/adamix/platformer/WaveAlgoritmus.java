package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;

import java.util.ArrayList;
import java.util.Random;

public class WaveAlgoritmus {
    public final int VRSTVASIZE = 16;
    public float learningRate = 0.001f;
    public ArrayList<Neu> firstVrstva = new ArrayList<>();
    public ArrayList<sixteenNeu> druhaVrstva = new ArrayList<>();
    public ArrayList<Float> vahyPosledniho = new ArrayList<>();
    public int vysledek;
    public Random random = new Random();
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
        loadVahy();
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
        vypocet = Math.min(vypocet, 20);
      // System.out.println("vypocet je " + vypocet);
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

        for (int i = 0; i < VRSTVASIZE; i++) {
            float eror = 0f;
            for (int j = 0; j < 16; j++) {
                eror += delta2.get(j) * druhaVrstva.get(j).vahy.get(i);
            }

            float delta = eror * (Z_vysledky1.get(i) > 0 ? 1f : 0f);
            delta1.add(delta);
        }
        // nastaveni output neuronu
        for (int i = 0; i < VRSTVASIZE; i++) {
            float gradient = A_vysledky2.get(i) * error;
            finalNeuron.vahy.set(i, finalNeuron.vahy.get(i) - learningRate * gradient);
        }
        finalNeuron.rusianBias -= learningRate * error;

        //nastaveni druhe vrstvy
        for (int i = 0; i < VRSTVASIZE; i++) {
            sixteenNeu neu = druhaVrstva.get(i);
            for (int j = 0; j < VRSTVASIZE; j++) {
                float gradient = delta2.get(i) * A_vysledky1.get(j);
                neu.vahy.set(j, neu.vahy.get(j) - learningRate * gradient);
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

    public void saveVahy() {
        Json json = new Json();
        json.setOutputType(JsonWriter.OutputType.json);
        StringBuilder stringBuilder = new StringBuilder();

        for (Neu neu : firstVrstva) {
            stringBuilder.append(neu.vahaHpHrace).append("±");
            stringBuilder.append(neu.vahaMnozstviAbilit).append("±");
            stringBuilder.append(neu.vahaWaagh).append("±");
            stringBuilder.append(neu.russianBias).append(";");
        }

        stringBuilder.append("\n");
        for (sixteenNeu neu : druhaVrstva) {
            for (float vaha : neu.vahy) {
                stringBuilder.append(vaha).append(",");
            }
            stringBuilder.append(neu.rusianBias).append(";");
        }
        stringBuilder.append("\n");

        for (float vaha : finalNeuron.vahy) {
            stringBuilder.append(vaha).append(",");
        }
        stringBuilder.append(finalNeuron.rusianBias);
        Gdx.files.local("wave_weights.txt").writeString(
            stringBuilder.toString(), false
        );
    }

    public void loadVahy() {
        if (!Gdx.files.local("wave_weights.txt").exists()) {
            mogExamples();
            return;
        }
        String[] vrstvy = Gdx.files.local("wave_weights.txt").readString().split("\n");
        String[] prvni = vrstvy[0].split(";");

        for (int i = 0; i < VRSTVASIZE; i++) {
            String[] hodnoty = prvni[i].split("±");
            Neu neu = firstVrstva.get(i);
            neu.vahaHpHrace = Float.parseFloat(hodnoty[0]);
            neu.vahaMnozstviAbilit = Float.parseFloat(hodnoty[1]);
            neu.vahaWaagh = Float.parseFloat(hodnoty[2]);
            neu.russianBias = Float.parseFloat(hodnoty[3]);
        }
        String[] druha = vrstvy[1].split(";");
        for (int i = 0; i < VRSTVASIZE; i++) {
            String[] hodnoty = druha[i].split(",");
            sixteenNeu neu = druhaVrstva.get(i);
            for (int j = 0; j < VRSTVASIZE; j++) {
                neu.vahy.set(j, Float.parseFloat(hodnoty[j]));
            }
            neu.rusianBias = Float.parseFloat(hodnoty[VRSTVASIZE]);
        }
        String[] posledni = vrstvy[2].split(",");
        for (int i = 0; i < VRSTVASIZE; i++) {
            finalNeuron.vahy.set(i, Float.parseFloat(posledni[i]));
        }
        finalNeuron.rusianBias = Float.parseFloat(posledni[VRSTVASIZE]);
    }

    public void mogExamples(){
        for (int i = 0; i < 10000000; i++) {
            int hp = random.nextInt(1,100);
            int mnozstviAbbil = random.nextInt(1, 20);
            int waagh = random.nextInt(1,100);
           int predict = howMany((float) hp / 100, waagh / 100f, mnozstviAbbil / 20f);
           int theTrue = Math.max(1, Math.min(20, Math.round((2 + 0.9f * waagh) * (0.6f + 0.4f * hp / 100f))));
           train((float) hp / 100, waagh / 100f, mnozstviAbbil / 10f, theTrue);
        }
    }
}

class Neu {
    public float russianBias = 0.67f;
    public float vahaHpHrace = 0.07f;
    public float vahaMnozstviAbilit = 0.005f;
    public float vahaWaagh = 0.45f;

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


