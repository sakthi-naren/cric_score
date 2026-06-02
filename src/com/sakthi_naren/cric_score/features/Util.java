package com.sakthi_naren.cric_score.features;

import java.util.Scanner;

public class Util {
    private final Scanner scan = new Scanner(System.in);

    public void printL(String textString) {
        System.out.println(textString);
    }

    public void print(String textString) {
        System.out.print(textString);
    }

    public void printErrorMessage(String message) {
        printL(message);
    }

    public void printEmptyLine() {
        System.out.println();
    }

    public int getInteger(String entireStringLabel) {
        while (true) {
            print(entireStringLabel);
            String input = scan.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                printEmptyLine();
                printErrorMessage("!!!Enter valid Integer!!!");
            }
        }
    }

    public String getString(String entireStringLabel) {
        print(entireStringLabel);
        return scan.nextLine();
    }
}