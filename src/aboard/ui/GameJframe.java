package aboard.ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJframe extends JFrame implements KeyListener, ActionListener {
    // 空白图片块在二维数组中的行下标。
    int x = 0;
    // 空白图片块在二维数组中的列下标。
    int y = 0;
    // 当前拼图图片资源路径前缀，后面会拼接图片编号和后缀名。
    String path = "images/animal_dog/animal_dog_";

    // 4 x 4 拼图数据，数字 15 表示空白块。
    int[][] data = new int[4][4];
    int[][] win = {{0, 1, 2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11}, {12, 13, 14, 15}};
    int step = 0;
    JMenuBar jMenuBar = new JMenuBar();
    JMenu aboutJMenu = new JMenu("关于我们");
    JMenu functionJMenu = new JMenu("功能");
    JMenu changeJMenu = new JMenu("更换图片");

    JMenuItem restartJMenuItem = new JMenuItem("重新游戏");
    JMenuItem reloginJMenuItem = new JMenuItem("重新登录");
    JMenuItem closeJMenuItem = new JMenuItem("关闭游戏");
    JMenuItem accountJMenuItem = new JMenuItem("公众号");
    JMenuItem animalJMenuItem = new JMenuItem("动物");
    JMenuItem lanscapeJMenuItem = new JMenuItem("风景");

    //构造方法
    public GameJframe() {
        // 初始化窗口、菜单、游戏数据和图片界面。
        initJFrame();
        initJMenu();
        initData();
        initImage();
        this.setVisible(true);
    }

    private void initData() {
        // 原始拼图编号，0-14 是图片碎片，15 是空白块。
            data = new int[][]{
                    {0, 1, 2, 3},
                    {4, 5, 6, 7},
                    {8, 9, 10, 11},
                    {12, 13, 14, 15}
            };
            x = 3;
            y = 3;

            Random random = new Random();

            for (int i = 0; i < 200; i++) {
                int dir = random.nextInt(4);

                if (dir == 0 && x > 0) { // 空白块上移
                    data[x][y] = data[x - 1][y];
                    data[x - 1][y] = 15;
                    x--;
                } else if (dir == 1 && x < 3) { // 空白块下移
                    data[x][y] = data[x + 1][y];
                    data[x + 1][y] = 15;
                    x++;
                } else if (dir == 2 && y > 0) { // 空白块左移
                    data[x][y] = data[x][y - 1];
                    data[x][y - 1] = 15;
                    y--;
                } else if (dir == 3 && y < 3) { // 空白块右移
                    data[x][y] = data[x][y + 1];
                    data[x][y + 1] = 15;
                    y++;
                }
            }
        }


    private void initImage() {
        // 重新绘制前先清空窗口中已有的拼图标签。
        this.getContentPane().removeAll();
        if (isWin()) {
            JLabel win = new JLabel(new ImageIcon("images/victory.png"));
            win.setBounds(193, 0, 200, 75);

            this.add(win);
        }
        // 按照 data 数组中的编号，把对应图片碎片放到窗口指定位置。
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num = data[i][j];
                JLabel label = new JLabel(new ImageIcon(path + num + ".png"));
                label.setBounds(105 * j + 83, 105 * i + 83, 105, 105);
                label.setBorder(new BevelBorder(BevelBorder.LOWERED));
                this.add(label);
            }
        }
        JLabel stepCount = new JLabel("步数：" + step);
        stepCount.setBounds(50, 30, 80, 20);
        this.add(stepCount);
        this.getContentPane().repaint();//刷新

    }

    private void initJFrame() {
        // 设置游戏主窗口的基础属性。
        this.setSize(603, 680);
        this.setTitle("拼图单机版 v1.0");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.addKeyListener(this);
    }

    private void initJMenu() {
        // 创建菜单栏和菜单项，目前这里只负责把菜单显示出来。


        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);


        changeJMenu.add(animalJMenuItem);
        changeJMenu.add(lanscapeJMenuItem);
        functionJMenu.add(changeJMenu);
        functionJMenu.add(restartJMenuItem);
        functionJMenu.add(closeJMenuItem);
        /*functionJMenu.add(reloginJMenuItem);*/

        aboutJMenu.add(accountJMenuItem);
        this.setJMenuBar(jMenuBar);
        restartJMenuItem.addActionListener(this);
        reloginJMenuItem.addActionListener(this);
        closeJMenuItem.addActionListener(this);
        accountJMenuItem.addActionListener(this);
        animalJMenuItem.addActionListener(this);
        lanscapeJMenuItem.addActionListener(this);


    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        // 按住 A 键时显示完整图片，方便玩家参考原图。
        if (code == 65) {
            if (isWin()) {
                return;
            }
            this.getContentPane().removeAll();
            JLabel all = new JLabel(new ImageIcon(path + ".png"));
            all.setBounds(83, 83, 420, 420);
            this.add(all);
            this.getContentPane().repaint();
        }


    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        // 根据方向键移动空白块周围的图片碎片。
        if (code == 37) {
            // 空白块已经在最右侧时，不能再向左移动图片。
            if (y == 3) {
                return;
            } else {
                if (isWin()) {
                    return;
                }
                System.out.println("向左移动");
                data[x][y] = data[x][y + 1];
                data[x][y + 1] = 15;
                y++;
                step++;
                initImage();
            }
        } else if (code == 38) {
            // 空白块已经在最下方时，不能再向上移动图片。
            if (x == 3) {
                return;
            } else {
                if (isWin()) {
                    return;
                }
                System.out.println("向上移动");
                data[x][y] = data[x + 1][y];
                data[x + 1][y] = 15;
                x++;
                step++;
                initImage();
            }
        } else if (code == 39) {
            // 空白块已经在最左侧时，不能再向右移动图片。
            if (y == 0) {
                return;
            } else {
                if (isWin()) {
                    return;
                }
                System.out.println("向右移动");
                data[x][y] = data[x][y - 1];
                data[x][y - 1] = 15;
                y--;
                step++;
                initImage();
            }
        } else if (code == 40) {
            // 空白块已经在最上方时，不能再向下移动图片。
            if (x == 0) {
                return;
            } else {
                if (isWin()) {
                    return;
                }
                System.out.println("向下移动");
                data[x][y] = data[x - 1][y];
                data[x - 1][y] = 15;
                x--;
                step++;
                initImage();
            }
        } else if (code == 65) {
            // 松开 A 键后恢复当前拼图界面。
            initImage();
        } else if (code == 87) {
            // 按 W 键把拼图数据直接设置为完成状态，作弊按键
            data = new int[][]{{0, 1, 2, 3}, {4, 5, 6, 7}, {8, 9, 10, 11}, {12, 13, 14, 15}};
            initImage();
            ;
        }
    }

    public boolean isWin() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++)
                if (data[i][j] != win[i][j])
                    return false;
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e.getSource();
        if (obj == restartJMenuItem) {
            step = 0;
            initData();
            initImage();
        } else if (obj == closeJMenuItem) {
            System.exit(0);
        } else if (obj == accountJMenuItem) {
            JDialog jDialog = new JDialog();
            JLabel label = new JLabel(new ImageIcon("images/wechat_qr_258.png"));
            label.setBounds(0, 0, 258, 258);
            jDialog.setSize(340, 340);
            jDialog.setAlwaysOnTop(true);
            jDialog.add(label);
            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);
        } else if (obj == animalJMenuItem) {
            Random random = new Random();
            int choose = random.nextInt(4);
            switch (choose) {
                case 0 -> path = "images/animal_dog/animal_dog_";

                case 1 -> path = "images/animal_cat/animal_cat_";

                case 2 -> path = "images/animal_panna/animal_panda_";

                case 3 -> path = "images/custom_yellow/custom_yellow_";
            }
            initData();
            initImage();

        } else if (obj == lanscapeJMenuItem) {
            Random random = new Random();
            int choose = random.nextInt(3);
            switch (choose) {
                case 0 -> path = "images/landscape_forest/landscape_forest_";
                case 1 -> path = "images/landscape_lake/landscape_lake_";
                case 2 -> path = "images/landscape_seaside/landscape_seaside_";
            }
            initData();
            initImage();
        }
       /*if (obj == reloginJMenuItem) {
           this.dispose();
           new LoginJframe();*/
    }
}


