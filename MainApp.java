package main;

import view.SwingView;

import javax.swing.*;

/**
 * Klasa MainApp është pika e nisjes së aplikacionit.
 */
public class MainApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SwingView gui = new SwingView();
            gui.setVisible(true);
        });
    }
}
