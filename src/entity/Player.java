package entity;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity{
    
    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gamePanel, KeyHandler keyH){
        this.gp = gamePanel;
        this.keyH = keyH;
    }

    public void setDefaultValue(){
        x = 100;
        y = 100;
        Speed = 4;
    }

    public void update(){
        if(keyH.upPressed){
            y -= 5;
        }
        else if(keyH.downPressed){
            y += 5;
        }
        else if(keyH.rightPressed){
            x += 5;
        }
        else if(keyH.leftPressed){
            x -= 5;
        }
    }



}
