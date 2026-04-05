import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    int WIDTH = 600;
    int HEIGHT = 600;
    int SIZE = 25;

    int[] x = new int[400];
    int[] y = new int[400];
    int bodyParts = 5;

    int foodX, foodY;
    char direction = 'R';
    boolean running = true;

    Timer timer;
    Random random;

    GamePanel() {
        random = new Random();
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);

        startGame();
    }

    public void startGame() {
        newFood();
        timer = new Timer(100, this);
        timer.start();
    }

    public void newFood() {
        foodX = random.nextInt(WIDTH / SIZE) * SIZE;
        foodY = random.nextInt(HEIGHT / SIZE) * SIZE;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        if (running) {

            // Food
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, SIZE, SIZE);

            // Snake
            for (int i = 0; i < bodyParts; i++) {
                if (i == 0)
                    g.setColor(Color.GREEN);
                else
                    g.setColor(new Color(45, 180, 0));

                g.fillRect(x[i], y[i], SIZE, SIZE);
            }

        } else {
            g.setColor(Color.WHITE);
            g.drawString("Game Over", 250, 300);
        }
    }

    public void move() {
        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case 'U':
                y[0] -= SIZE;
                break;
            case 'D':
                y[0] += SIZE;
                break;
            case 'L':
                x[0] -= SIZE;
                break;
            case 'R':
                x[0] += SIZE;
                break;
        }
    }

    public void checkFood() {
        if (x[0] == foodX && y[0] == foodY) {
            bodyParts++;
            newFood();
        }
    }

    public void checkCollisions() {

        // Self collision
        for (int i = bodyParts; i > 0; i--) {
            if (x[0] == x[i] && y[0] == y[i]) {
                running = false;
            }
        }

        // Wall collision
        if (x[0] < 0 || x[0] >= WIDTH || y[0] < 0 || y[0] >= HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkFood();
            checkCollisions();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_LEFT:
                if (direction != 'R')
                    direction = 'L';
                break;

            case KeyEvent.VK_RIGHT:
                if (direction != 'L')
                    direction = 'R';
                break;

            case KeyEvent.VK_UP:
                if (direction != 'D')
                    direction = 'U';
                break;

            case KeyEvent.VK_DOWN:
                if (direction != 'U')
                    direction = 'D';
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
}