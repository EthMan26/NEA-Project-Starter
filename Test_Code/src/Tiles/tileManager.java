package Tiles;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;

public class tileManager{
    GamePanel gp;
    Tile[] tile;

    public tileManager(GamePanel gp){
        this.gp = gp;
        tile = new Tile[25];
        getTileImg();
    }
    public void getTileImg(){
        try{
            tile[0] = new Tile();
            tile[0].tileImage = ImageIO.read(getClass().getResourceAsStream("/backrounds/water.png"));
            tile[1] = new Tile();
            tile[1].tileImage = ImageIO.read(getClass().getResourceAsStream("/backrounds/path.png"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void draw(Graphics2D g2){
        int col = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while(col< gp.maxScreenCol && row< gp.maxScreenRow){
            g2.drawImage(tile[0].tileImage,x,y,gp.tileSize,gp.tileSize,null);
            col++;
            x+= gp.tileSize;
            if(col == gp.maxScreenCol){
                col =0;
                x = 0;
                row ++;
                y= y+gp.tileSize;
            }
        }

        for(int i=0;i<gp.maxScreenRow; i++){
            g2.drawImage(tile[1].tileImage,gp.tileSize*7,i*gp.tileSize,gp.tileSize,gp.tileSize,null);
            g2.drawImage(tile[1].tileImage,gp.tileSize*8,i*gp.tileSize,gp.tileSize,gp.tileSize,null);
        }

    }

}
