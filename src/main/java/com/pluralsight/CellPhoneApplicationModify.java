package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplicationModify {
    public static void main(String[] args) {
        // Create a new instance of CellPhone
        CellPhoneModify cellPhone1 = new CellPhoneModify();
        CellPhoneModify cellPhone2 = new CellPhoneModify();

        // Create a scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for cell phone information and set the properties
        System.out.print("What is the serial number? ");
        int serialNumber = scanner.nextInt();  // Read integer value
        cellPhone1.setSerialNumber(serialNumber);
        scanner.nextLine();  // Consume newline

        System.out.print("What model is the phone? ");
        String model = scanner.nextLine();  // Read entire line till newline
        cellPhone1.setModel(model);

        System.out.print("Who is the carrier? ");
        String carrier = scanner.nextLine();
        cellPhone1.setCarrier(carrier);

        System.out.print("What is the phone number? ");
        String phoneNumber = scanner.nextLine();
        cellPhone1.setPhoneNumber(phoneNumber);

        System.out.print("Who is the owner of the phone? ");
        String owner = scanner.nextLine();
        cellPhone1.setOwner(owner);
        //Copy the above of this comment and change cellPhone1 to cellPhone2.

        cellPhone2.setOwner("Dana");
        cellPhone2.setPhoneNumber("201-837-1158");
        cellPhone2.setModel("iphone");
        cellPhone2.setCarrier("T-mobile");
        cellPhone2.setSerialNumber(3231876);

        // Close the scanner
        scanner.close();

        display(cellPhone1);
        display(cellPhone2);

        cellPhone1.dial(cellPhone2.getPhoneNumber());
        cellPhone2.dial(cellPhone1.getPhoneNumber());
    }
    public static void display(CellPhoneModify phone){
        System.out.println("\nCellPhone Details:");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner() + "\n\n");
    }
}