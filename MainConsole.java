package main;

import view.ConsoleView;

/**
 * MainConsole nis versionin Console (CLI) të aplikacionit.
 */
public class MainConsole {

    public static void main(String[] args) {
        ConsoleView console = new ConsoleView();
        console.shfaqMenu();
    }
}
