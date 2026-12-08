package com.TicTocToe;

import java.util.Scanner;

public class TicTocToe {

    static char[][] board = new char[3][3];
    static char player = 'X';
    static Scanner s = new Scanner(System.in);
    private static int row;
    private static int col;

    public static void main(String[] args) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = ' ';
            }
        }

        System.out.println("start game!!!!!!");
        while (true) {
            printBoard();
            System.out.println(player + "'s turn");
            System.out.println("player choose row(0-2)");
            int row = s.nextInt();
            System.out.println("player choose col(0-2)");
            int col = s.nextInt();
            System.out.println("(" + row + ", " + col + ")");
            
            if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != ' ') {
                System.out.println("invalid move plz choose again");
                continue;
            }
            board[row][col] = player;

            if (checkWinner()) {
                printBoard();
                System.out.println(player + " wins!!!!");
                break;
            }

           
            if (isFull()) {
                printBoard();
                System.out.println("Match Draw!!");
                break;
            }

            if (player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }
        }
    }

    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }

    static boolean checkWinner() {
      
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return true;
            }
        }
       
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }
        return false;
    }

    static boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}