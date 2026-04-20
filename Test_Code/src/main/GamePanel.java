package main;

import Tiles.tileManager;
import main.Keys;
import sprites.player;

import java.awt.*;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable{
    final int ogTileSize = 64;
    final double scale = 1;

    public final int tileSize = (int) (ogTileSize * scale);
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public int screenWidth = tileSize * maxScreenCol;
    public int screenHeight = tileSize * maxScreenRow;
    Keys keyused = new Keys();
    Thread gameTime;


    public int FPS =67;
    player you= new player(this,keyused);

    tileManager TM = new tileManager(this);

    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.white);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyused);
        this.setFocusable(true);
    }

    public void start(){
        gameTime = new Thread(this);
        gameTime.start();
    }

    @Override
    public void run() {

        double drawTimeChange = 1000000000/FPS;
        double delta =0;
        long lastTime = System.nanoTime();
        long currentTime;

        while(gameTime != null){
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawTimeChange;
            lastTime = currentTime;
            if(delta >= 1){
                update();
                repaint();
                delta --;
            }
        }

    }
    public void update(){
        you.update();
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        TM.draw(g2);
        you.paintComponent(g2);

        g2.dispose();
    }


}


