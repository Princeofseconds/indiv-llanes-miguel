package com.joysistvi.s12.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator {

    static Scanner scanner = new Scanner(System.in);
    static boolean running = true;

    public static void main(String[] args) {
        dialUssdCode();
        scanner.close();
    }

    static void dialUssdCode() {
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD Code!");
            return;
        }

        promptMainMenu();
    }

    static void promptMainMenu() {

        while (running) {
            System.out.println();
            System.out.println("        * Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int mainChoice = getInput("Enter a choice: ");

            switch (mainChoice) {
                case 1:
                    goPlusPromo();
                    break;
                case 2:
                    goPromo();
                    break;
                case 3:
                    goExtraPromo();
                    break;
                case 4:
                    unli5GPromo();
                    break;
                case 5:
                    allNetPromo();
                    break;
                case 0:
                    exitMethod();
                    break;
                default:
                    System.out.println("Invalid Input. Please try again.");
                    break;
            }
        }
    }

    static void goPlusPromo() {

        while (running) {
            System.out.println();
            System.out.println("        *** Go+ Promos ***");
            System.out.println("    [1] Go+99");
            System.out.println("    [2] Go+129");
            System.out.println("    [3] Go+149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int promoChoice = getInput("Enter a choice: ");

            switch (promoChoice) {
                case 1:
                    promoDetailsMenu("Go+99", 8, 8);
                    break;
                case 2:
                    promoDetailsMenu("Go+129", 16, 16);
                    break;
                case 3:
                    promoDetailsMenu("Go+149", 32, 32);
                    break;
                case 4:
                    return; // back to the main menu
                case 0:
                    exitMethod();
                    return;
                default:
                    System.out.println("Invalid Input. Please try again.");
                    break;
            }
        }
    }

    static void goPromo() {

        while (running) {
            System.out.println();
            System.out.println("        *** Go Promos ***");
            System.out.println("    [1] Go50");
            System.out.println("    [2] Go90");
            System.out.println("    [3] Go120");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int promoChoice = getInput("Enter a choice: ");

            switch (promoChoice) {
                case 1:
                    promoDetailsMenu("Go50", 5, 2);
                    break;
                case 2:
                    promoDetailsMenu("Go90", 8, 4);
                    break;
                case 3:
                    promoDetailsMenu("Go120", 12, 0);
                    break;
                case 4:
                    return; // back to the main menu
                case 0:
                    exitMethod();
                    return;
                default:
                    System.out.println("Invalid Input. Please try again.");
                    break;
            }
        }
    }

    static void goExtraPromo() {

        while (running) {
            System.out.println();
            System.out.println("        *** GoEXTRA Promos ***");
            System.out.println("    [1] GoEXTRA99");
            System.out.println("    [2] GoEXTRA129");
            System.out.println("    [3] GoEXTRA149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int promoChoice = getInput("Enter a choice: ");

            switch (promoChoice) {
                case 1:
                    promoDetailsMenu("GoEXTRA99", 8, 0);
                    break;
                case 2:
                    promoDetailsMenu("GoEXTRA129", 10, 0);
                    break;
                case 3:
                    promoDetailsMenu("GoEXTRA149", 12, 0);
                    break;
                case 4:
                    return; // back to the main menu
                case 0:
                    exitMethod();
                    return;
                default:
                    System.out.println("Invalid Input. Please try again.");
                    break;
            }
        }
    }

    static void unli5GPromo() {

        while (running) {
            System.out.println();
            System.out.println("        *** UNLI 5G Promos ***");
            System.out.println("    [1] UNLI 5G 99");
            System.out.println("    [2] UNLI 5G 149");
            System.out.println("    [3] UNLI 5G 199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int promoChoice = getInput("Enter a choice: ");

            switch (promoChoice) {
                case 1:
                    promoDetailsMenu("UNLI 5G 99", 0, 0);
                    break;
                case 2:
                    promoDetailsMenu("UNLI 5G 149", 0, 0);
                    break;
                case 3:
                    promoDetailsMenu("UNLI 5G 199", 0, 0);
                    break;
                case 4:
                    return; // back to the main menu
                case 0:
                    exitMethod();
                    return;
                default:
                    System.out.println("Invalid Input. Please try again.");
                    break;
            }
        }
    }

    static void allNetPromo() {

        while (running) {
            System.out.println();
            System.out.println("        *** ALLNET Promos ***");
            System.out.println("    [1] ALLNET99");
            System.out.println("    [2] ALLNET149");
            System.out.println("    [3] ALLNET199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int promoChoice = getInput("Enter a choice: ");

            switch (promoChoice) {
                case 1:
                    promoDetailsMenu("ALLNET99", 1, 0);
                    break;
                case 2:
                    promoDetailsMenu("ALLNET149", 1, 0);
                    break;
                case 3:
                    promoDetailsMenu("ALLNET199", 1, 0);
                    break;
                case 4:
                    return; // back to the main menu
                case 0:
                    exitMethod();
                    return;
                default:
                    System.out.println("Invalid Input. Please try again.");
                    break;
            }
        }
    }

    static void promoDetailsMenu(String promoName, int gb, int freeGB) {

        while (running) {
            System.out.println();
            System.out.println("        *** " + promoName + " Promo ***");
            System.out.println("-> " + getPromoDetails(promoName, gb, freeGB));
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int actionChoice = getInput("Enter a choice: ");

            if (actionChoice == 1) {
                System.out.println();
                System.out.println("You are now subscribed to " + promoName);
                running = false;
            } else if (actionChoice == 2) {
                System.out.println();
                System.out.println("Exiting...");
                running = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    static void exitMethod() {

        while (running) {
            System.out.println();
            System.out.println("Are you sure that you want to exit the program?");
            System.out.println("[Y] Yes - Exit Program");
            System.out.println("[N] No - Return to Main Menu");
            System.out.print("Enter your choice: ");
            String exitChoice = scanner.nextLine().trim();

            if (exitChoice.equalsIgnoreCase("Y")) {
                System.out.println("Exiting...");
                running = false;
            } else if (exitChoice.equalsIgnoreCase("N")) {
                System.out.println("Returning Back to Main Menu");
                return;
            } else {
                System.out.println("Invalid Input. Please enter Y or N.");
            }
        }
    }

    // Keeps asking until the user enters a valid integer
    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    // Returns the correct promo description using the values from the previous documentation
    static String getPromoDetails(String promoName, int gb, int freeGB) {

        switch (promoName) {
            case "Go+99":
            case "Go+129":
            case "Go+149":
                return "Get " + gb + " GB for all sites + " + freeGB + "GB";
            case "Go50":
                return "Get " + gb + " GB for all sites + " + freeGB + " GB for social apps valid for 3 days";
            case "Go90":
                return "Get " + gb + " GB for all sites + " + freeGB + " GB for social apps valid for 7 days";
            case "Go120":
                return "Get " + gb + " GB for all sites + unli allnet texts valid for 7 days";
            case "GoEXTRA99":
                return "Get " + gb + " GB for all sites + unli allnet texts valid for 7 days";
            case "GoEXTRA129":
                return "Get " + gb + " GB for all sites + unli allnet texts valid for 10 days";
            case "GoEXTRA149":
                return "Get " + gb + " GB for all sites + unli allnet texts and calls valid for 10 days";
            case "UNLI 5G 99":
                return "Unlimited 5G data valid for 3 days";
            case "UNLI 5G 149":
                return "Unlimited 5G data valid for 7 days";
            case "UNLI 5G 199":
                return "Unlimited 5G data valid for 15 days";
            case "ALLNET99":
                return "Get 1 GB per day + unli allnet calls and texts valid for 7 days";
            case "ALLNET149":
                return "Get 1 GB per day + unli allnet calls and texts valid for 15 days";
            case "ALLNET199":
                return "Get 1 GB per day + unli allnet calls and texts valid for 30 days";
            default:
                return "Get " + gb + " GB for all sites + " + freeGB + "GB";
        }
    }
}
