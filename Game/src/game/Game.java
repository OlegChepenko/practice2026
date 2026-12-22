
package game;
 /* @author ОлегЧепенко*/
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;


public class Game extends JFrame{
    
    private static Game game_game;
    private static long last_frame_time;
    private static Image shtonk;
    private static Image snowflake;
    private static Image end;
    private static float drop_left = 200;
    private static float drop_top = -100;
    private static float drop_v = 300; 
    private static int score = 0; 
    private static boolean game_over = false;
    private static float shtonk_x = 3;
    private static float shtonk_v = 20;
            
            
    public static void main(String[] args)throws IOException{
        shtonk = ImageIO.read(Game.class.getResourceAsStream("SHTONK.jpg"));
        snowflake = ImageIO.read(Game.class.getResourceAsStream("snowflake.png"));
        end = ImageIO.read(Game.class.getResourceAsStream("end.png"));
        System.out.println(end);
        game_game = new Game();
        game_game.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game_game.setLocation(200, 50);
        game_game.setSize(900, 600);
        game_game.setResizable(false);
        last_frame_time = System.nanoTime();
        GameField game_field = new GameField();
        game_field.addMouseListener(new MouseAdapter() {
           @Override
           public void mousePressed(MouseEvent e) {
               int x = e.getX();
               int y = e.getY();
               float drop_right = drop_left + snowflake.getWidth(null);
               float drop_bottom = drop_top + snowflake.getHeight(null);
               boolean is_drop = x >= drop_left && x <= drop_right && y >= drop_top && y <= drop_bottom;
               
               if(is_drop) {   
               drop_top = -100;
               drop_left = (int) (Math.random() * (game_field.getWidth() - snowflake.getWidth(null)));
               drop_v = drop_v +4;
               score++;
               game_game.setTitle("Score: " + score);
               }
           }
        });
    
        game_game.add(game_field);
        game_game.setVisible(true);
    }
public static void onRepaint(Graphics g){
    //g.drawImage(shtonk, 3, 5, null);
    g.drawImage(shtonk, (int)shtonk_x, 5, null);
    //если игра окончена, показать завершающую картнику game_over:
    if (game_over){
    g.drawImage(end, 210, 150, null);
    return;
    }
    long current_time = System.nanoTime();
    //float delt_time = (current_time - last_frame_time) * 0.00000001f;
    float delt_time = (current_time - last_frame_time) / 1_000_000_000f;
    last_frame_time = current_time;
    drop_top = drop_top + drop_v * delt_time;
    
    //логотип теперь тоже ездит туда-сюда
        shtonk_x = shtonk_x + shtonk_v * delt_time;

    if (shtonk_x >= 63) {
        shtonk_v = -20;
    }

    if (shtonk_x <= 3) {
        shtonk_v = 20;
    }
    
    //g.fillOval(10, 10, 200, 100);
    //g.drawImage(snowflake, 50, 250, null);
    g.drawImage(snowflake, (int)drop_left, (int)drop_top, null);
    //if(drop_top>game_game.getHeight()) g.drawImage(end, 210, 150, null); 

// захотелось мне явную переменную завести. 
    if (drop_top > game_game.getHeight()) {
    game_over = true;
        System.out.println("Игра окончена");
}

}    

public static class GameField extends JPanel{
    
@Override
protected void paintComponent(Graphics g){

    super.paintComponent(g);
        onRepaint(g);
        repaint();
}

}
  }



