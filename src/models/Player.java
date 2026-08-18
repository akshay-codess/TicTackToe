package models;

import java.util.Scanner;

public class Player {
    private String name;
    private char aSymbol;

    private PlayerType type;

    public Player(String name, char aSymbol, PlayerType type) {
        this.name = name;
        this.aSymbol = aSymbol;
        this.type = type;
    }

    public Move decideMove(Board board) {
        Scanner in = new Scanner(System.in);
        System.out.println("Please tell me the row starting from 0:");
        int row = in.nextInt();
        System.out.println("Please tell me the col starting from 0:");
        int col = in.nextInt();

        return new Move(this, new Cell(row, col));
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getaSymbol() {
        return aSymbol;
    }

    public void setaSymbol(char aSymbol) {
        this.aSymbol = aSymbol;
    }

    public PlayerType getType() {
        return type;
    }

    public void setType(PlayerType type) {
        this.type = type;
    }
}
