package lastpencil;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static String bot = "";
    public static Random random = new Random();
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        startGame(sc);
        sc.close();
    }

    public static void startGame(Scanner sc) {
        String player1 = "John";
        String player2 = "Jack";
        System.out.println("How many pencils would you like to use:");
        int pencils = inputInitialPencils(sc);

        System.out.printf("Who will be the first (%s, %s)%n",  player1, player2);
        String currentPlayer = enterInitialPlayer(sc, player1,  player2);
        bot = player2;//currentPlayer.equals(player1) ? player2 : player1;

        printPencils(pencils);
        playRound(sc, currentPlayer, player1, player2, pencils);
    }

    public static void playRound(Scanner sc, String currentPlayer, String p1, String p2, int pencils) {
        while (pencils > 0) {
            System.out.println(String.format("%s's turn!", currentPlayer));
            int take = takePencils(sc, currentPlayer, pencils);
            if ((pencils - take) < 0) {
                System.out.println("Too many pencils were taken");
            } else {
                pencils -= take;
                printPencils(pencils);
                currentPlayer = currentPlayer.equals(p1) ? p2 : p1;
            }
        }

        System.out.println(currentPlayer + " won!");
    }

    public static String enterInitialPlayer(Scanner sc, String p1, String p2) {
        String currentPlayer = "";
        while (!(currentPlayer = sc.nextLine()).equals(p1) && !currentPlayer.equals(p2)) {
            System.out.println(String.format("Choose between '%s' and '%s'", p1, p2));
        }
        return currentPlayer;
    }

    public static boolean isNumericPencils(String input) {
        return input != null && !input.startsWith("-") && input.matches("[0-9]+");
    }

    public static boolean isPositivePencils(int pencils) {
        return pencils > 0;
    }

    public static void printPencils(int pencils) {
        if (pencils <= 0) return;
        for (int i = 1; i <= pencils; i++) {
            System.out.print("|");
        }
        System.out.println();
    }

    public static int takePencils(Scanner sc, String currentPlayer, int pencils) {
        if (currentPlayer.equals(bot)) {
            int r = botStrategy(pencils);
            System.out.println(r);
            return r;
        }

        return humanInputStrategy(sc);
    }

    public static int humanInputStrategy(Scanner sc) {
        String input;
        int pencils = 0;
        while (!isNumericPencils((input = sc.nextLine()))
                || !isPositivePencils((pencils = Integer.parseInt(input)))
                || pencils > 3
        ) {
            System.out.println("Possible values: '1', '2' or '3'");
        }

        return pencils;
    }

    public static int botStrategy(int pencils) {

        if (pencils == 1) return 1;
        if (pencils > 1 && pencils <= 4)
            return pencils - 1;
        if (pencils % 4 == 0) return 3;

        int dis = pencils % 4 - 1;
        return (dis == 0) ? random.nextInt(3) + 1 : dis;
    }

    public static int inputInitialPencils(Scanner sc) {
        String inPencil;
        int pencils;

        if (isNumericPencils((inPencil = sc.nextLine()))) {
            if (isPositivePencils((pencils = Integer.parseInt(inPencil))))
                return pencils;
            System.out.println("The number of pencils should be positive");
        } else {
            System.out.println("The number of pencils should be numeric");
        }

        return inputInitialPencils(sc);
    }
}
