package TicTacToe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class TicTacToe implements ActionListener {

    JFrame frame;
    JButton[] buttons = new JButton[9];
    boolean playerX = true; // true = X's turn, false = O's turn
    JLabel statusLabel;
    JPanel panel;

    // hold the sounds
    Clip clipX;
    Clip clipO;

    Clip win;
    Clip draw;
    Clip gameSound;

    // this method will be responsible for playing a sound when the use click on the button or when he when;


    private Clip loadClip(String path) {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(path));
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            return clip;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void playSound(Clip clip) {
        if (clip != null) {
            clip.setFramePosition(0); // rewind
            clip.start();
        }
    }


    public TicTacToe() {
        frame = new JFrame("TicTacToe");
        frame.setSize(800, 850);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        // load the sounds
        clipX = loadClip("src/TicTacToe/sound_X.wav");
        clipO = loadClip("src/TicTacToe/sound_O.wav");
        win = loadClip("src/TicTacToe/win_sound.wav");
        draw = loadClip("src/TicTacToe/draw_sound.wav");
        gameSound = loadClip("src/TicTacToe/sound_game.wav");




        // Status label
        statusLabel = new JLabel("X's Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 24));
        frame.add(statusLabel, BorderLayout.NORTH);

        // Panel for buttons
        panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));
        frame.add(panel, BorderLayout.CENTER);


        // Create 9 buttons
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
            buttons[i].setBackground(Color.magenta);
            panel.add(buttons[i]);
        }

        frame.setVisible(true);
        playSound(gameSound);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        // If the button is already marked, do nothing
        if (!clicked.getText().equals("")) {
            return;
        }

        clicked.setEnabled(false);

        // Mark with X or O
        if (playerX) {
            playSound(clipX);
            clicked.setText("X");
            statusLabel.setText("O's Turn");
        } else {
            playSound(clipO);
            clicked.setText("O");
            statusLabel.setText("X's Turn");
        }

        // Check winner
        if (checkWinner()) {
            playSound(win);
            statusLabel.setText((playerX ? "X" : "O") + " Wins!");
            disableButtons();
            frame.getContentPane().setBackground(Color.cyan);
            panel.setBackground(Color.cyan);
        } else if (isDraw()) {
            playSound(draw);
            statusLabel.setText("It's a Draw!");
            frame.getContentPane().setBackground(Color.orange);
            panel.setBackground(Color.orange);

        }

        // Switch turn
        playerX = !playerX;
    }

    private boolean checkWinner() {
        String[][] board = new String[3][3];
        for (int i = 0; i < 9; i++) {
            board[i / 3][i % 3] = buttons[i].getText();
        }

        // Check rows, columns, diagonals
        for (int i = 0; i < 3; i++) {
            if (!board[i][0].equals("") &&
                    board[i][0].equals(board[i][1]) &&
                    board[i][1].equals(board[i][2]))
                return true;

            if (!board[0][i].equals("") &&
                    board[0][i].equals(board[1][i]) &&
                    board[1][i].equals(board[2][i]))
                return true;
        }

        if (!board[0][0].equals("") &&
                board[0][0].equals(board[1][1]) &&
                board[1][1].equals(board[2][2]))
            return true;

        if (!board[0][2].equals("") &&
                board[0][2].equals(board[1][1]) &&
                board[1][1].equals(board[2][0]))
            return true;

        return false;
    }

    private boolean isDraw() {
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    private void disableButtons() {
        for (JButton button : buttons) {
            button.setEnabled(false);
        }
    }
}

