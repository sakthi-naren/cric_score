package com.sakthi_naren.features;

import com.sakthi_naren.features.CustomMatch.CustomMatchView;
import com.sakthi_naren.features.DemoMatch.DemoMatchView;


public class MainView {
    private final Util view = new Util();
    private final CustomMatchView customMatchSimulator = new CustomMatchView();
    private final DemoMatchView demoMatchSimulator = new DemoMatchView();

    public void init() {
        printCricScoreMainHeader();
        char choice = 0;
        do {
            String input = view.getString("SHALL WE START A MATCH (Y/N) : ");

            if(input.trim().isEmpty()) continue;

            choice = input.toLowerCase().charAt(0);

            switch(choice) {
                case 'y' -> {
                    view.printEmptyLine();
                    getMatchTypeFromUser();
                }
                case 'n' -> {
                    view.printEmptyLine();
                    view.printL("Thank you!");
                }
                default -> {
                    view.printEmptyLine();
                    view.printL("!!!ENTER VALID CHARACTER!!!");
                    view.printEmptyLine();

                }
            }
        }while(choice != 'n');
    }


    private void getMatchTypeFromUser() {
        int choice;
        do {

            choice = view.getInteger("""
                    ====================
                    Enter the match type
                    ====================
                    1.Custom
                    2.Demo
                    Your choice : 
                    """);
            switch(choice) {
                case 1 -> {
                    view.printL("Feature yet to get Implemented!!!");
                    choice = 0;
                }
                case 2 -> demoMatchSimulator.init();
                default -> view.printErrorMessage("!!!ENTER VALID CHOICE!!!");
            }
        }while(choice > 2 || choice < 1);


    }

    private void printCricScoreMainHeader() {
        view.printL("""
        ==========================================================================================================================
        WELCOME TO CRIC_SCORE
        ==========================================================================================================================
        """);
    }

    private void exitApp() {
        System.exit(1);
    }
}
