import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;

import org.junit.*;

import javax.imageio.ImageIO;

public class hoge extends Frame implements ActionListener ,KeyListener {
    public static Label label = new Label();
    public static Card card2 = new Card();
    public static ReadImageComponent image;

    static {
        try {
            image = new ReadImageComponent();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    String str = "";

    public static ArrayDeque<String> card = new ArrayDeque<String>(52);

    hoge() throws Exception {
        Color col2 = new Color(0,0,0);
        Color col3 = new Color(200,0,0);
        Frame frame = new Frame();
        frame.setAlwaysOnTop(true);
        frame.setBackground(col2);
        String imageFilename = "C:/tamago.png";
        Image img = ImageIO.read(new File(imageFilename));
        frame.setIconImage(img);
        frame.addWindowListener ( new WindowAdapter () {
            public void windowClosing (WindowEvent we) {
                System.exit(0);
            }
        });
        frame.setTitle("トマトパスタ");
        frame.setSize(920 ,680);

        GridBagLayout gnt = new GridBagLayout();
        GridBagConstraints cont = new GridBagConstraints();
        frame.setLayout(gnt);


        frame.setVisible(true);

        label.setText("");
        label.setForeground(col3);
        label.setFont(new Font("SANS_SERIF", 20, 20));
        label.setPreferredSize(new Dimension(400,30));
        label.setVisible(true);
        cont.gridx =1;
        cont.gridy =1;
        cont.gridheight =1;
        cont.gridwidth = 1;
        cont.insets = new Insets(100, 0, 0,350);
        gnt.setConstraints(label,cont);
        frame.add(label);



        Button btn3 = new Button("find");
        btn3.setPreferredSize(new Dimension(50,50));
        cont.gridx = 0;
        cont.gridy = 0;
        cont.gridheight = 1;
        cont.gridwidth = 0;
        cont.insets = new Insets(35, 0, 0, 205);
        gnt.setConstraints(btn3, cont);
        frame.add(btn3);
        btn3.setVisible(true);



        Button btn2 = new Button("コピー");
        btn2.setPreferredSize(new Dimension(150,50));
        cont.gridx = 0;
        cont.gridy = 0;
        cont.gridheight = 1;
        cont.gridwidth = -1;
        cont.insets = new Insets(35, 0, 0, -347);
        gnt.setConstraints(btn2, cont);
        btn2.setVisible(true);
        frame.add(btn2);
        Button btn4 = new Button("貼付");
        btn4.setPreferredSize(new Dimension(200,50));
        btn4.setVisible(true);
        cont.gridx = 1;
        cont.gridy = 0;
        cont.gridheight = 2;
        cont.gridwidth = -4;
        cont.insets = new Insets(195, 0, 100, 355);
        gnt.setConstraints(btn4, cont);
        frame.add(btn4);
        cont.gridx = 1;
        cont.gridy = 0;
        cont.gridheight =2;
        cont.gridwidth = -5;
        cont.insets = new Insets(45, 0, 60, 355);
        gnt.setConstraints(image, cont);
        frame.add(image);
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btn2.setFocusable(false);
                btn4.setFocusable(false);
                btn3.setFocusable(false);
            }
        });
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btn3.setFocusable(false);
                btn2.setFocusable(false);
                btn4.setFocusable(false);
            }
        });














        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){

                try {
                    Robot robot = new Robot();
                    robot.mouseMove(1500, 1000);
                    robot.mousePress(MouseEvent.BUTTON1_DOWN_MASK);
                    robot.mouseRelease(MouseEvent.BUTTON1_DOWN_MASK);
                    robot.keyPress(KeyEvent.VK_CONTROL);
                    robot.keyPress(KeyEvent.VK_V);
                    robot.keyRelease(KeyEvent.VK_V);
                    robot.keyRelease(KeyEvent.VK_CONTROL);
                    robot.keyPress(KeyEvent.VK_ENTER);
                    robot.keyRelease(KeyEvent.VK_ENTER);
                    robot.mouseMove(990, 540);

                } catch (AWTException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                btn4.setFocusable(false);
                btn3.setFocusable(false);
                btn2.setFocusable(false);
            }


        });


// コマンドの実行が完了するまで待ちます



        card = card2.setDeck();
        frame.setVisible(true);

        frame.addKeyListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_BACK_SPACE){
            str = "";
        }
        str += e.getKeyChar();
        label.setText(str);
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}