package me.adamix.platformer;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture image;
    public ShapeRenderer shape;
    public Entity entity;

    //public KontrolaKolizi colisionListener;
    //public CSO randomTest;
    public World world;
    //public CSO zem;
    public TileMap map ;
    public static int WORLDSIZE = 50;
    public OrthographicCamera camera;
    public int tihove_zrychleni = 0;
    Movement movement;
    public Hrac hrac;
    public Enemy enemy;
    GameplayCore core ;

    @Override
    public void create() {
        batch = new SpriteBatch();
        shape = new ShapeRenderer();
        image = new Texture("libgdx.png");
        world = new World(new Vector2(0, tihove_zrychleni), true);
        movement = new Movement(WORLDSIZE);
        //entity = new Entity(shape, 50,150,50,50, world, WORLDSIZE, camera, movement);
        map = new TileMap(world);
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 1920, 1200);
       core =  new GameplayCore(shape, movement,world,camera,WORLDSIZE);


       // hrac = new Hrac(shape, 500,500,50,50, world, WORLDSIZE, camera, movement);
        //enemy = new Enemy(shape, 500,500,50,50, world, WORLDSIZE, camera, movement, hrac);
       // colisionListener = new KontrolaKolizi(hrac);
       // zem = new CSO(0, 0, 10, 640, world);   // pozor: přepíše proměnnou zem z řádku výše
       // randomTest = new CSO(50, 50, 40, 50, world);
       // world.setContactListener(colisionListener);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        batch.begin();
        batch.end();
        //randomTest.drawCSO();
        // zem.drawCSO();
        //huiht uyh gytrewqasdfghjkl,mnbvcxz bhg bvh bhhkb gy gu
        // map.draw();
        core.doIt();
        //colisionListener.respawn();
        world.step(1 / 60f, 6, 2);
    }

    @Override
    public void dispose() {
        core.dispose();
        batch.dispose();
        image.dispose();
        shape.dispose();
        world.dispose();
    }
}
