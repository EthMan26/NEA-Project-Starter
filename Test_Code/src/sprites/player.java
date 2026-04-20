package sprites;
import main.GamePanel;
import main.Keys;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class player extends entities{
    GamePanel gp;
    Keys key;
    public boolean vertv = true;
    public boolean acrossv = true;

    public player(GamePanel gp,Keys key){
        this.gp = gp;
        this. key = key;
        defaultPlayer(100,100,4);
        getPlayerVisulas();
    }

    public void defaultPlayer(int x,int y,int Speed){
        this.x =x;
        this.y =y;
        this.Speed = Speed;
        direction = "down";
    }
    public void getPlayerVisulas(){
        try{
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/up_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/player/up_2.png"));
            up3 = ImageIO.read(getClass().getResourceAsStream("/player/up_1.png"));
            up4 = ImageIO.read(getClass().getResourceAsStream("/player/up_2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/player/left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/player/left_2.png"));
            left3 = ImageIO.read(getClass().getResourceAsStream("/player/left_3.png"));
            left4 = ImageIO.read(getClass().getResourceAsStream("/player/left_4.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/player/right_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/player/right_2.png"));
            right3 = ImageIO.read(getClass().getResourceAsStream("/player/right_3.png"));
            right4 = ImageIO.read(getClass().getResourceAsStream("/player/right_4.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/player/down_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/player/down_2.png"));
            dft = ImageIO.read(getClass().getResourceAsStream("/player/dft.png"));
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    public void update(){
        if(!Keys.six_seven) {
            if (key.up || key.left || key.right || key.down) {
                if (key.up) {
                    direction = "up";
                    y -= Speed;
                }
                if (key.down) {
                    direction = "down";
                    y += Speed;
                }
                if (key.left) {
                    direction = "left";
                    x -= Speed;
                }
                if (key.right) {
                    direction = "right";
                    x += Speed;
                }
                if (x <= 0) {
                    x = 0;
                } else if (x >= (gp.screenWidth - gp.tileSize)) {
                    x = (gp.screenWidth - gp.tileSize);
                }
                if (y <= 0) {
                    y = 0;
                } else if (y >= (gp.screenHeight - gp.tileSize)) {
                    y = (gp.screenHeight - gp.tileSize);
                }
                spriteCounter++;
                if (spriteCounter > 10) {
                    if (spriteNum < 4) {
                        spriteNum++;
                    } else if (spriteNum == 4) {
                        spriteNum = 1;
                    }
                    spriteCounter = 0;
                }
            } else {
                direction = "default";
            }
        }else{
            gp.FPS*=25;
            Speed=5;
            direction = "default";
            if(acrossv){
                x+=Speed;
            }else{
                x-=Speed;
            }if(vertv){
                y-=Speed;
            }else{
                y+=Speed;
            }
            if (x <= 0) {
                x = 0;
                acrossv = true;
            } else if (x >= (gp.screenWidth - gp.tileSize)) {
                x = (gp.screenWidth - gp.tileSize);
                acrossv = false;
            }
            if (y <= 0) {
                y = 0;
                vertv = false;
            } else if (y >= (gp.screenHeight - gp.tileSize)) {
                y = (gp.screenHeight - gp.tileSize);
                vertv = true;
            }
        }
    }
    public void paintComponent(Graphics g2){

        BufferedImage img = null;
        BufferedImage testImg = up1;

        switch (direction){
            case "up":
                if(spriteNum==1) {
                    img = up1;
                }if(spriteNum==2){
                    img = up2;
                }if(spriteNum==3){
                    img = up3;
                }if(spriteNum==4){
                    img = up4;
                }
                break;
            case "down":
                if(spriteNum==1) {
                    img = down1;
                }if(spriteNum==2) {
                    img = down2;
                }
                break;
            case "left":
                if(spriteNum==1) {
                    img = left1;
                }if(spriteNum==2){
                    img = left2;
                }if(spriteNum==3) {
                    img = left3;
                }if(spriteNum==4){
                    img = left4;
                }
                break;
            case "right":
                if(spriteNum==1) {
                    img = right1;
                }if(spriteNum==2){
                    img = right2;
                }if(spriteNum==3){
                    img = right3;
                }if(spriteNum==4){
                    img = right4;
                }
                break;
            case "default":
                img =dft;
                break;
        }
        g2.drawImage(img,x,y,gp.tileSize,gp.tileSize,null);
    }

}
