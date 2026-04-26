package io.test;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;

public class Player {

    TextureAtlas textureAtlas;
    //Animation<Sprite> animation = new Animation<>(1f, textureAtlas.createSprite("player_0001"));
    Sprite sprite;
    float x = 0f;
    float y = 0.50f;
    boolean facingLeft = false;
    int time = 0;
    int index = 3;
    TextureAtlas textureMovement;

   float timer = 0f;
   float delay = 0.13f;

   int currentFRAME = 1;
   int MAX_FRAMES = 5;




    public Player(TextureAtlas textureAtlas, TextureAtlas textureAtlasMovement){
        this.textureAtlas = textureAtlas;
        this.textureMovement = textureAtlasMovement;
        //textureRegion = textureAtlas.findRegion("0001");

        //animation = new Animation<>(0.0033f, textureAtlas.createSprite("player"));

        //stateTime += Gdx.graphics.getDeltaTime();
        //sprite = animation.getKeyFrame(stateTime, true);

        sprite = textureAtlas.createSprite("0001");

    }

    public void draw(SpriteBatch sp){

        sprite.setPosition(x, y);
        sprite.setSize(1,1);
        sprite.setFlip(facingLeft, false); // flip horizontally if facing left

        sprite.draw(sp);

    }

    public void movement(){
        float speed = 3.0f;
        float delta = Gdx.graphics.getDeltaTime();


        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)){
            x += speed * delta;
            //sprite = textureAtlas.createSprite("player", 4);
            facingLeft = false;
            //currentFRAME++;

            timer += delta;
            if(timer >= delay){
                timer = 0f;
                currentFRAME++;
                if(currentFRAME > MAX_FRAMES)
                    currentFRAME = 1;
            }

            sprite.setRegion(textureMovement.findRegion("player", currentFRAME));

        }else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x += -speed * delta;
            //sprite.flip(true, false);
            //sprite = textureAtlas.createSprite("player", 4);

            facingLeft = true;
            timer += delta;
            if(timer >= delay){
                timer = 0f;
                currentFRAME++;
                if(currentFRAME > MAX_FRAMES)
                    currentFRAME = 1;
            }

            sprite.setRegion(textureMovement.findRegion("player", currentFRAME));


        }else{
            sprite = textureAtlas.createSprite("player", 1);
        }

        if(Gdx.input.isKeyPressed(Input.Keys.SPACE)){
            sprite = textureAtlas.createSprite("player", 6);
        }
    }

}



//textureAtlas = new TextureAtlas("sunshineActual.atlas");
//this is how the assets are loaded. NOT the sprite jsut the info


// animation = new Animation<>(0.15f, textureAtlas.createSprites("player"), Animation.PlayMode.LOOP);
//uses, loads and basically is the whole point of texture atlas so sprite comes from animation


