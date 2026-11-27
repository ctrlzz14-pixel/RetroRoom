package picture;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import utils.ScreenConverter;

public class MarioScene implements Drawable, Updatable {
    private final double x;
    private final double y;
    private final double w;
    private final double h;
    private static final int GRID_W = 64;
    private static final int GRID_H = 48;
    private static final int MARIO_WIDTH = 6;
    private static final int MARIO_HEIGHT = 11;
    private static final int MARIO_GROUND_Y = 29;
    private double marioX = 12;
    private double jumpHeight = 0;
    private final double marioSpeed = 10;
    private double cloudOffset = 0;
    private final double cloudSpeed = 2;
    private final int coinX = 41;
    private final int coinY = 11;
    private static final int COIN_WIDTH = 5;
    private static final int COIN_HEIGHT = 6;
    private final Color coinColor =
            new Color(255, 220, 64);
    private final Color coinLightColor =
            new Color(255, 243, 161);
    private boolean coinCollected = false;
    private int score = 0;

    public MarioScene(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        try {
            g2d.clipRect(
                    sc.x(x),
                    sc.y(y),
                    sc.d(w),
                    sc.d(h)
            );
            drawBackground(g2d, sc);
            drawClouds(g2d, sc);
            drawPipe(g2d, sc);
            drawGround(g2d, sc);
            drawCoin(g2d, sc);
            drawMario(g2d, sc);
            drawHud(g2d, sc);
        } finally {
            g2d.dispose();
        }
    }

    private void drawBackground(Graphics2D g,
                                ScreenConverter sc) {
        fillCells(g, sc,
                0, 0,
                GRID_W, GRID_H,
                new Color(83, 159, 255));
    }

    private void drawHud(Graphics2D g,
                         ScreenConverter sc) {
        g.setColor(Color.WHITE);
        g.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                Math.max(10, sc.d(h * 0.08))
        ));
        g.drawString(
                "MARIO",
                sc.x(x + w * 0.06),
                sc.y(y + h * 0.10)
        );
        g.drawString(
                String.format("SCORE %04d", score),
                sc.x(x + w * 0.50),
                sc.y(y + h * 0.10)
        );
    }

    private void drawClouds(Graphics2D g,
                            ScreenConverter sc) {
        Graphics2D g2d = (Graphics2D) g.create();
        int offset = sc.x(x + w * cloudOffset / GRID_W)
                - sc.x(x);
        int screenWidth = sc.x(x + w) - sc.x(x);
        g2d.translate(-offset, 0);
        drawCloud(g2d, sc, 8, 10);
        drawCloud(g2d, sc, 33, 10);
        g2d.translate(screenWidth, 0);
        drawCloud(g2d, sc, 8, 10);
        drawCloud(g2d, sc, 33, 10);
        g2d.dispose();
    }

    private void drawCloud(Graphics2D g,
                           ScreenConverter sc,
                           int gx, int gy) {
        Color cloud = new Color(242, 242, 242);
        fillCells(g, sc,
                gx + 1, gy,
                4, 2, cloud);
        fillCells(g, sc,
                gx, gy + 1,
                6, 2, cloud);
        fillCells(g, sc,
                gx + 1, gy + 3,
                4, 1, cloud);
    }

    private void drawPipe(Graphics2D g,
                          ScreenConverter sc) {
        Color pipeMain = new Color(73, 170, 82);
        Color pipeDark = new Color(46, 124, 56);
        Color pipeTop = new Color(96, 197, 102);
        fillCells(g, sc,
                48, 31,
                8, 11, pipeMain);
        fillCells(g, sc,
                47, 29,
                10, 3, pipeTop);
        fillCells(g, sc,
                54, 31,
                2, 11, pipeDark);
        fillCells(g, sc,
                55, 29,
                2, 3, pipeDark);
    }

    private void drawGround(Graphics2D g,
                            ScreenConverter sc) {
        Color ground = new Color(227, 141, 84);
        Color line = new Color(200, 114, 61);
        fillCells(g, sc,
                0, 41,
                GRID_W, 7, ground);
        fillCells(g, sc,
                0, 40,
                GRID_W, 1, line);
    }

    private void drawCoin(Graphics2D g,
                          ScreenConverter sc) {
        if (coinCollected) {
            return;
        }
        fillCells(g, sc,
                coinX + 1, coinY,
                3, 6, coinColor);
        fillCells(g, sc,
                coinX, coinY + 1,
                5, 4, coinColor);
        fillCells(g, sc,
                coinX + 2, coinY + 1,
                1, 4, coinLightColor);
    }

    private void drawMario(Graphics2D g,
                           ScreenConverter sc) {
        Color red = new Color(214, 52, 52);
        Color blue = new Color(60, 93, 214);
        Color skin = new Color(255, 204, 153);
        Color brown = new Color(113, 73, 43);
        Color dark = new Color(70, 45, 29);
        int x0 = (int) Math.round(marioX);
        int y0 = MARIO_GROUND_Y
                - (int) Math.round(jumpHeight);
        fillCells(g, sc, x0 + 1, y0,
                4, 1, red);
        fillCells(g, sc, x0, y0 + 1,
                5, 1, red);
        fillCells(g, sc, x0 + 1, y0 + 2,
                1, 1, brown);
        fillCells(g, sc, x0 + 2, y0 + 2,
                2, 1, skin);
        fillCells(g, sc, x0 + 4, y0 + 2,
                1, 1, dark);
        fillCells(g, sc, x0 + 1, y0 + 3,
                1, 1, brown);
        fillCells(g, sc, x0 + 2, y0 + 3,
                3, 1, skin);
        fillCells(g, sc, x0 + 1, y0 + 4,
                4, 1, red);
        fillCells(g, sc, x0, y0 + 5,
                2, 1, red);
        fillCells(g, sc, x0 + 4, y0 + 5,
                2, 1, red);
        fillCells(g, sc, x0 + 2, y0 + 5,
                2, 1, blue);
        fillCells(g, sc, x0 + 1, y0 + 6,
                4, 2, blue);
        fillCells(g, sc, x0, y0 + 6,
                1, 1, skin);
        fillCells(g, sc, x0 + 5, y0 + 6,
                1, 1, skin);
        fillCells(g, sc, x0 + 1, y0 + 8,
                1, 2, brown);
        fillCells(g, sc, x0 + 4, y0 + 8,
                1, 2, brown);
        fillCells(g, sc, x0, y0 + 10,
                2, 1, dark);
        fillCells(g, sc, x0 + 4, y0 + 10,
                2, 1, dark);
    }

    private void collectCoin() {
        if (coinCollected) {
            return;
        }
        int marioLeft = (int) Math.round(marioX);
        int marioTop = MARIO_GROUND_Y
                - (int) Math.round(jumpHeight);
        int marioRight = marioLeft + MARIO_WIDTH;
        int marioBottom = marioTop + MARIO_HEIGHT;
        boolean collision =
                marioLeft < coinX + COIN_WIDTH
                        && marioRight > coinX
                        && marioTop < coinY + COIN_HEIGHT
                        && marioBottom > coinY;
        if (collision) {
            coinCollected = true;
            score += 100;
        }
    }

    private void updateJump() {
        double jumpStart = 34;
        double jumpEnd = 62;
        if (marioX > jumpStart && marioX < jumpEnd) {
            double progress = (marioX - jumpStart)
                    / (jumpEnd - jumpStart);
            jumpHeight = 22 * Math.sin(
                    Math.PI * progress
            );
        } else {
            jumpHeight = 0;
        }
    }

    @Override
    public void update(double dt) {
        marioX += marioSpeed * dt;
        updateJump();
        collectCoin();
        if (marioX >= GRID_W) {
            marioX = -MARIO_WIDTH;
            jumpHeight = 0;
            coinCollected = false;
        }
        cloudOffset += cloudSpeed * dt;
        cloudOffset %= GRID_W;
    }

    private void fillCells(Graphics2D g,
                           ScreenConverter sc,
                           double gx,
                           double gy,
                           double gw,
                           double gh,
                           Color color) {
        double wx = x + w * gx / GRID_W;
        double wy = y + h * gy / GRID_H;
        double ww = w * gw / GRID_W;
        double wh = h * gh / GRID_H;
        g.setColor(color);
        g.fillRect(
                sc.x(wx),
                sc.y(wy),
                Math.max(1, sc.d(ww)),
                Math.max(1, sc.d(wh))
        );
    }
}
