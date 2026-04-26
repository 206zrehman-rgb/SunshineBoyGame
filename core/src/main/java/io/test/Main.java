package io.test;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {

    SpriteBatch spriteBatch;
    FitViewport viewport;

    TextureAtlas textureAtlas;
    TextureAtlas textureAtlasMove;
    //Sprite sprite;

    //Animation<Sprite> animation;
    Player player;
    Texture bg;

    @Override
    public void create() {
        // Prepare your application here.

        //sunshineTexture = new Texture("sunshine.png");

        spriteBatch = new SpriteBatch();
        viewport = new FitViewport(8, 5);


        textureAtlas = new TextureAtlas("sunshineActual.atlas");
        textureAtlasMove = new TextureAtlas("sunshineMovement.atlas");
        //animation = new Animation<>(0.15f, textureAtlas.createSprites("player"), Animation.PlayMode.LOOP);
        player = new Player(textureAtlas, textureAtlasMove);
        bg = new Texture("TestBG.png");
//
    }

    @Override
    public void resize(int width, int height) {
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        //if(width <= 0 || height <= 0) return;

        viewport.update(width, height, true);


        // Resize your application here. The parameters represent the new window size.
    }

    @Override
    public void render() {
        // Draw your application here.
        //input();
        //logic();
        //draw();
        player.movement();


        ScreenUtils.clear(Color.BLACK);
        viewport.apply();


        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);//viewport adn sprites togather

        //stateTime += Gdx.graphics.getDeltaTime();
        //Sprite sprite = animation.getKeyFrame(stateTime, true);
        //sprite.setX(stateTime * 250 % (Gdx.graphics.getWidth() + 400) - 200);


        spriteBatch.begin();

        spriteBatch.draw(bg, 0,0,viewport.getWorldWidth(), viewport.getWorldHeight());
        player.draw(spriteBatch);

        spriteBatch.end();



    }

    public void input(){
//        float speed = 3.0f;
//        float delta = Gdx.graphics.getDeltaTime();
//
//        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)){
//            sprite.translateX(speed * delta);
//        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
//            sprite.translateX(-speed * delta);
//        }

    }

    public void logic(){

    }

    public void draw(){

    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy application's resources here.
    }
}
