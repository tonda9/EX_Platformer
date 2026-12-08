package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.*;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;
import java.util.HashMap;

public class Entity {
    public float positionX;
    public float positionY;
    public int vyska;
    public int sirka;
    public int squere_sirka;
    public int squere_vyska;
    public Movement movement;
    public int MAXmuvement;
    public float targetX;
    public float targetY;
    public boolean moving = false;
    public int speed = 300;
    public int POmocPLSnezvladamTo = 0;

   // public boolean isOnGround;
    //public boolean necoNaPravo;
    //public boolean necoNaLevo;
    private SpriteBatch batch;
    private Texture image;
    public ShapeRenderer shape;
    public World world;
    //BodyDef bodyDef;
    //Body body;
    int WORLDSIZE;
    public Camera camera;
    ShapeRenderer shapeRenderer = new ShapeRenderer();
    Color color = new Color();
    int playerGridPositionX;
    int playerGridPositionY;
    public int hp;
    public boolean canPlay = false;




    public Entity(ShapeRenderer shape, float positionX, float positionY, int vyska, int sirka, World world, int WORLDSIZE, Camera camera, Movement movement) {
        this.shape = shape;
        this.vyska = vyska;
        this.positionY = positionY;
        this.positionX = positionX;
        this.sirka = sirka;
        this.movement = movement;

        this.world = world;
        this.WORLDSIZE = WORLDSIZE;
        this.camera = camera;

        create();
    }

    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");
        /*bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(positionX, positionY);
        bodyDef.fixedRotation = true;
        body = world.createBody(bodyDef);
        */
        squere_sirka = Gdx.graphics.getWidth() / WORLDSIZE;
        squere_vyska = Gdx.graphics.getHeight() / WORLDSIZE;


        /*PolygonShape ctverec = new PolygonShape();
        ctverec.setAsBox(sirka / 2, vyska / 2);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = ctverec;
        fixtureDef.density = 0.8f;
        fixtureDef.friction = 0.4f;
        fixtureDef.restitution = 0.0f;
        Fixture fixture = body.createFixture(fixtureDef);
        fixture.setUserData("Player");
        ctverec.dispose();

        detector("HracDetektorPrava", "prava");
        detector("HracDetektorDole", "dole");
        detector("HracDetektorLeva", "leva");
         */
    }

   /* public void detector(String jmeno_detektoru, String ff){
        PolygonShape contactDetector = new PolygonShape();
        if (ff.equals("dole")) {
            contactDetector.setAsBox(sirka / 2 * 0.9f, vyska * 0.02f, new Vector2(0, -vyska / 2), 0);
        } else if (ff.equals("prava")) {
            contactDetector.setAsBox(sirka * 0.02f, vyska / 2 * 0.9f, new Vector2(sirka / 2, 0), 0);
        } else if (ff.equals("leva")) {
            contactDetector.setAsBox(sirka * 0.02f, vyska / 2 * 0.9f, new Vector2(-sirka / 2, 0), 0);
        }
        FixtureDef sensorDef = new FixtureDef();
        sensorDef.shape = contactDetector;
        sensorDef.isSensor = true;
        Fixture detectorKolizi = body.createFixture(sensorDef);
        detectorKolizi.setUserData(jmeno_detektoru);
        contactDetector.dispose();
    }

    public void gravitaceIg(){
        Vector2 vector = body.getLinearVelocity();
       // System.out.println("vector y je " + vector.y);
        if (vector.y <= 0){
            body.setGravityScale(2.5f);
        } else if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
            body.setGravityScale(1f);
        }else {
            if (vector.y < 25 && vector.y > -5){
                vector.y -= 25;
            }

            vector.y -= 10;
            body.setGravityScale(4f);
        }
       // System.out.println(body.getGravityScale());
    }

 */
    public void aktualizacePozice() {
        playerGridPositionX = (int)(positionX  / squere_sirka);
        playerGridPositionY = (int)(positionY / squere_vyska);
    }

    public void drawCtverec() {
        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.rect(positionX - sirka / 2 , positionY - vyska / 2, sirka, vyska);
        shape.end();
    }

    public void doIt(){
        aktualizacePozice();
        //zvyeazneniCtvercu();
        drawCtverec();
        //gravitaceIg();
       // zmacknutiMysi();
      animaceMovementu();
    }

    public void animaceMovementu(){
       if (!moving) return;
        float dx = targetX - positionX;
        float dy = targetY - positionY;

        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        if (distance <= 1) {
            positionX = targetX;
            positionY = targetY;
            moving = false;
            canPlay = false;
            return;
        }
        float step =  speed* Gdx.graphics.getDeltaTime();

        positionX += dx / distance * step;
        positionY += dy / distance * step;
    }


    public void pohyb(int gridX, int gridY) {
        /*if (Gdx.input.isKeyPressed(Input.Keys.D) && !necoNaPravo&& !test) {
                System.out.println(Gdx.graphics.getWidth());
                System.out.println(positionY);
                body.setLinearVelocity(+(Gdx.graphics.getWidth() / WORLDSIZE), body.getLinearVelocity().y);
                test = true;
            //clampToScreen();
                //struct.positionX+= 3;
        } else if (Gdx.input.isKeyPressed(Input.Keys.A) && !necoNaLevo) {
                body.setLinearVelocity(-(Gdx.graphics.getWidth() / WORLDSIZE), body.getLinearVelocity().y);
                //struct.positionX -= 3;
                //clampToScreen();
        } else {
            body.setLinearVelocity(0, body.getLinearVelocity().y);
            //clampToScreen();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && isOnGround) {

            body.setLinearVelocity(body.getLinearVelocity().x, 40);
        }

         */

        ;
        if (!canPlay) return;

        ArrayList<Str> cesta = A(playerGridPositionX, playerGridPositionY, gridX, gridY);
            if (cesta.size() <= 1){
                canPlay = false;
                return;
            }
            if (cesta.size() <= MAXmuvement){
                cesta.removeLast();
                Str str = cesta.getLast();targetX = str.x * squere_sirka + squere_sirka / 2f;
                targetY = str.y * squere_vyska + squere_vyska / 2f;

            }else {
                Str str = cesta.get(MAXmuvement);
                targetX = str.x * squere_sirka + squere_sirka / 2f;
                targetY = str.y * squere_vyska + squere_vyska / 2f;
            }
            //ty 2 if dole jsou zbytecne takze smazat kdyby se lagovala hra 01000111 01100111
            if (POmocPLSnezvladamTo < cesta.size() -1){
                POmocPLSnezvladamTo ++;
            }else {
                POmocPLSnezvladamTo = 0;
            }
            moving = true;
            animaceMovementu();
    }

    public ArrayList<Str> A(int ActualgridX,int ActualGridY, int targetGridX, int targetGridy){

        ArrayList<Str> finalSouradnice = new ArrayList<>();
        ArrayList<Str> visited = new ArrayList<>();
        HashMap<Str, Integer> mapa = new HashMap<>();
        Str start = new Str();
        start.x = ActualgridX;
        start.y = ActualGridY;
        mapa.put(start, 0);
        Str previos = start;


        while (ActualgridX != targetGridX || ActualGridY != targetGridy){
        ArrayList<Integer> ceny = new ArrayList<>();
        ArrayList<Str> pozice = new ArrayList<>();
        int[][] smery = { {0,1}, {1,0}, {0,-1}, {-1,0}};

        for (int[] ints : smery) {
            Str str = new Str();
            str.x = ActualgridX + ints[0];
            str.y = ActualGridY + ints[1];
            if (movement.map.containsKey(str)){
                if (!visited.contains(str)) {
                    if (movement.map.get(str) == null) {
                        ceny.add(hCalculate(str.x, str.y, targetGridX, targetGridy) + mapa.get(previos) +1);
                        pozice.add(str);
                        mapa.put(str, mapa.get(previos) +1);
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

        finalSouradnice.add(pozice.get(index ));
        visited.add(pozice.get(index));

        ActualgridX = pozice.get(index).x;
        ActualGridY = pozice.get(index).y;
        previos = pozice.get(index);
        }
        return finalSouradnice;
    }

    public int hCalculate(int ActualgridX,int ActualGridY, int targetGridX, int targetGridy){
        int dx = Math.abs(ActualgridX - targetGridX) ;
        int dy = Math.abs(ActualGridY - targetGridy);
        return dx + dy;
    }

    /*private void clampToScreen() {
        float minX = sirka / 2f;
        float maxX = Gdx.graphics.getWidth() - vyska / 2f;
        float x = body.getPosition().x;
        float y = body.getPosition().y;

        if (x < minX) {
            body.setTransform(minX, y, 0f);
        } else if (x > maxX) {
            body.setTransform(maxX, y, 0f);
        }
    }
    */

}
