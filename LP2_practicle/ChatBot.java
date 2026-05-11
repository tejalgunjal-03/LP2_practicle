import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String userInput;
        String name;

        System.out.println("=======================================");
        System.out.println("      SMART CUSTOMER CHATBOT");
        System.out.println("=======================================");

        System.out.println("Bot : Hello! Welcome to our store.");
        System.out.print("Bot : May I know your name? ");

        name = sc.nextLine();

        System.out.println("Bot : Hi " + name + "! How can I help you?");

        System.out.println("\nYou can ask about:");
        System.out.println("- products");
        System.out.println("- laptop");
        System.out.println("- mobile");
        System.out.println("- headphones");
        System.out.println("- smart watch");
        System.out.println("- price");
        System.out.println("- offers");
        System.out.println("- delivery");
        System.out.println("- payment");
        System.out.println("- contact");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {

            System.out.print("You : ");
            userInput = sc.nextLine().toLowerCase();

            if (userInput.equals("hi") || userInput.equals("hello")) {

                System.out.println("Bot : Hello " + name + "! How can I help you?");

            } 
            else if (userInput.equals("products") || userInput.equals("product")) {

                System.out.println("Bot : Available products are:");
                System.out.println("1. Laptop");
                System.out.println("2. Mobile");
                System.out.println("3. Headphones");
                System.out.println("4. Smart Watch");

            } 
            else if (userInput.equals("laptop")) {

                System.out.println("Bot : We have Dell, HP, Lenovo and Apple laptops.");

            } 
            else if (userInput.equals("mobile")) {

                System.out.println("Bot : We have Samsung, Apple, OnePlus and Xiaomi mobiles.");

            } 
            else if (userInput.equals("headphones")) {

                System.out.println("Bot : We have Sony, JBL and Bose headphones.");

            } 
            else if (userInput.equals("smart watch")) {

                System.out.println("Bot : We have Apple Watch, Samsung Watch and Fitbit.");

            } 
            else if (userInput.equals("price")) {

                System.out.println("Bot : Price ranges are:");
                System.out.println("Laptop : $500 - $2000");
                System.out.println("Mobile : $200 - $1500");
                System.out.println("Headphones : $50 - $500");
                System.out.println("Smart Watch : $100 - $1000");

            } 
            else if (userInput.equals("offers")) {

                System.out.println("Bot : We currently offer:");
                System.out.println("10% discount on laptops");
                System.out.println("20% discount on selected mobiles");

            } 
            else if (userInput.equals("delivery")) {

                System.out.println("Bot : Free delivery available on orders above $50.");
                System.out.println("Delivery time: 3 to 5 business days.");

            } 
            else if (userInput.equals("payment")) {

                System.out.println("Bot : We accept:");
                System.out.println("1. Credit/Debit Cards");
                System.out.println("2. Net Banking");
                System.out.println("3. UPI");
                System.out.println("4. Cash on Delivery");

            } 
            else if (userInput.equals("contact")) {

                System.out.println("Bot : Contact us at:");
                System.out.println("Email : support@gmail.com");
                System.out.println("Phone : 9876543210");

            } 
            else if (userInput.equals("bye")) {

                System.out.println("Bot : Thank you for visiting our store!");
                System.out.println("Bot : Have a great day!");
                break;

            } 
            else {

                System.out.println("Bot : Sorry, I didn't understand that.");
                System.out.println("Please use these keywords:");
                System.out.println("products, price, offers, delivery, payment, contact");
            }
        }

        sc.close();
    }
}