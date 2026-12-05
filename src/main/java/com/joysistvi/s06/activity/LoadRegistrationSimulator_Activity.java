package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator_Activity {
    public static void main(String[] args) {

        // Program that simulates a mobile network USSD menu
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dial *6767# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine();

        // Without loops, the user can retry only once
        if (!ussdCode.equals("*6767#")) {
            System.out.println("Invalid USSD Code. Please try again.");
            System.out.print("Enter USSD Code: ");
            ussdCode = scanner.nextLine();
        }

        if (ussdCode.equals("*6767#")) {

            System.out.println();
            System.out.println("* Load Registration *");
            System.out.println("    [1] Go");
            System.out.println("    [2] GoEXTRA");
            System.out.println("    [3] GoSUPREME");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.print("Enter a choice: ");
            int mainChoice = scanner.nextInt();

            String promoName = "";
            String promoDetails = "";
            boolean isValidPromo = true;
            int promoChoice;

            switch (mainChoice) {
                case 1:
                    System.out.println();
                    System.out.println("*** Go Promos ***");
                    System.out.println("    [1] Go50");
                    System.out.println("    [2] Go90");
                    System.out.println("    [3] Go120");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for Go promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "Go50";
                            promoDetails = "Get 5 GB for all sites + 2 GB for social apps valid for 3 days";
                            break;
                        case 2:
                            promoName = "Go90";
                            promoDetails = "Get 8 GB for all sites + 4 GB for social apps valid for 7 days";
                            break;
                        case 3:
                            promoName = "Go120";
                            promoDetails = "Get 12 GB for all sites + unli allnet texts valid for 7 days";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 2:
                    System.out.println();
                    System.out.println("*** GoEXTRA Promos ***");
                    System.out.println("    [1] GoEXTRA99");
                    System.out.println("    [2] GoEXTRA129");
                    System.out.println("    [3] GoEXTRA149");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for GoEXTRA promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "GoEXTRA99";
                            promoDetails = "Get 8 GB for all sites + unli allnet texts valid for 7 days";
                            break;
                        case 2:
                            promoName = "GoEXTRA129";
                            promoDetails = "Get 10 GB for all sites + unli allnet texts valid for 10 days";
                            break;
                        case 3:
                            promoName = "GoEXTRA149";
                            promoDetails = "Get 12 GB for all sites + unli allnet texts and calls valid for 10 days";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 3:
                    System.out.println();
                    System.out.println("*** GoSUPREME Promos ***");
                    System.out.println("    [1] GoSUPREME99");
                    System.out.println("    [2] GoSUPREME199");
                    System.out.println("    [3] GoSUPREME299");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for GoSUPREME promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "GoSUPREME99";
                            promoDetails = "Get 6 GB no-expiry data + unli allnet texts valid for 5 days";
                            break;
                        case 2:
                            promoName = "GoSUPREME199";
                            promoDetails = "Get 10 GB no-expiry data + 30 texts + 30 minutes calls";
                            break;
                        case 3:
                            promoName = "GoSUPREME299";
                            promoDetails = "Get 18 GB no-expiry data + 70 texts + 70 minutes calls";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 4:
                    System.out.println();
                    System.out.println("*** UNLI 5G Promos ***");
                    System.out.println("    [1] UNLI 5G 99");
                    System.out.println("    [2] UNLI 5G 149");
                    System.out.println("    [3] UNLI 5G 199");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for UNLI 5G promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "UNLI 5G 99";
                            promoDetails = "Unlimited 5G data valid for 3 days";
                            break;
                        case 2:
                            promoName = "UNLI 5G 149";
                            promoDetails = "Unlimited 5G data valid for 7 days";
                            break;
                        case 3:
                            promoName = "UNLI 5G 199";
                            promoDetails = "Unlimited 5G data valid for 15 days";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                case 5:
                    System.out.println();
                    System.out.println("*** ALLNET Promos ***");
                    System.out.println("    [1] ALLNET99");
                    System.out.println("    [2] ALLNET149");
                    System.out.println("    [3] ALLNET199");
                    System.out.print("Enter a choice: ");
                    promoChoice = scanner.nextInt();

                    // Nested switch for ALLNET promos
                    switch (promoChoice) {
                        case 1:
                            promoName = "ALLNET99";
                            promoDetails = "Get 1 GB per day + unli allnet calls and texts valid for 7 days";
                            break;
                        case 2:
                            promoName = "ALLNET149";
                            promoDetails = "Get 1 GB per day + unli allnet calls and texts valid for 15 days";
                            break;
                        case 3:
                            promoName = "ALLNET199";
                            promoDetails = "Get 1 GB per day + unli allnet calls and texts valid for 30 days";
                            break;
                        default:
                            isValidPromo = false;
                            break;
                    }
                    break;

                default:
                    isValidPromo = false;
                    break;
            }

            if (isValidPromo) {
                System.out.println();
                System.out.println("*** " + promoName + " Promo ***");
                System.out.println("-> " + promoDetails);
                System.out.println("    [1] Subscribe");
                System.out.println("    [2] Exit");
                System.out.print("Enter a choice: ");
                int actionChoice = scanner.nextInt();

                if (actionChoice == 1) {
                    System.out.println();
                    System.out.println("Thank you for subscribing to " + promoName + "!");
                    System.out.println("Maintain at least 1 point balance in your account to continue using the promo.");
                } else if (actionChoice == 2) {
                    System.out.println();
                    System.out.println("Exiting.... Thank you.");
                } else {
                    System.out.println();
                    System.out.println("Invalid Option");
                }
            } else {
                System.out.println();
                System.out.println("Invalid Option");
            }

        } else {
            System.out.println("Invalid USSD Code. Access denied.");
        }

        scanner.close();
    }
}
