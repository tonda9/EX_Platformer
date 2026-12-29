package me.adamix.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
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
    public float stateTime;

   // public boolean isOnGround;
    //public boolean necoNaPravo;
    //public boolean necoNaLevo;
    public SpriteBatch batch;
    public Texture image;
    public ShapeRenderer shape;
    public World world;
    //BodyDef bodyDef;
    //Body body;
    int WORLDSIZE;
    public OrthographicCamera camera;
    ShapeRenderer shapeRenderer = new ShapeRenderer();
    Color color = new Color();
   public int playerGridPositionX;
    public int playerGridPositionY;
    public int hp = 100;
    public boolean canPlay = false;
    public boolean finishMove = false;
    public Texture spriteSheet;
    public boolean pojeb = true;
    public Animation<TextureRegion> animace;


    public Entity(ShapeRenderer shape, float positionX, float positionY, int vyska, int sirka, World world, int WORLDSIZE, OrthographicCamera camera, Movement movement, SpriteBatch batch) {
        this.shape = shape;
        this.vyska = vyska;
        this.positionY = positionY;
        this.positionX = positionX;
        this.sirka = sirka;
        this.movement = movement;

        this.world = world;
        this.WORLDSIZE = WORLDSIZE;
        this.camera = camera;
        this.batch = batch;

        create();
    }

    public void create() {

        //spriteSheet = new Texture("enemy1.png");

        /*bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(positionX, positionY);
        bodyDef.fixedRotation = true;
        body = world.createBody(bodyDef);
        */
        squere_sirka = 100;
        squere_vyska = 100;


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
    public void nacteniBaseAnimace(){
        TextureRegion[][] docasne = TextureRegion.split(spriteSheet, 100,100);
        TextureRegion[] snimky = new TextureRegion[docasne[0].length];
        for (int i = 0; i < docasne[0].length; i++) {
            snimky[i] = docasne[0][i];
        }
        animace = new Animation<>(0.1f, snimky);
        animace.setPlayMode(Animation.PlayMode.LOOP);
    }

    public void aktualizacePozice() {
        playerGridPositionX = (int)(positionX  / squere_sirka);
        playerGridPositionY = (int)(positionY / squere_vyska);
    }

    public void drawCtverec() {

        stateTime += Gdx.graphics.getDeltaTime();
        TextureRegion aktualniSnimek = animace.getKeyFrame(stateTime, true);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(aktualniSnimek, positionX - sirka / 2f, positionY - vyska / 2f, sirka, vyska);
        batch.end();
    }

    public void zvyrazneni(){
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.rect(positionX - sirka / 2f, positionY - vyska / 2f, sirka, vyska);
        shapeRenderer.end();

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
            finishMove = true;
            return;
        }
        float step =  speed* Gdx.graphics.getDeltaTime();

        positionX += dx / distance * step;
        positionY += dy / distance * step;
    }

/*
    public void pohyb(int gridX, int gridY) {
        if (Gdx.input.isKeyPressed(Input.Keys.D) && !necoNaPravo&& !test) {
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
    }*/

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
