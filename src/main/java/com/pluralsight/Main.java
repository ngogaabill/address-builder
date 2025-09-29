package com.pluralsight;


import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StringBuilder billingAddress = new StringBuilder();
        StringBuilder shippnigAdress = new StringBuilder();

        Scanner scnr = new Scanner(System.in);
        System.out.print("Provide the followng informaton:\nFull name: ");
        String name = scnr.nextLine();
        System.out.print("Billing Street:");
        String billingStreet = scnr.nextLine();
        billingAddress.append(billingStreet).append("\n");
        System.out.print("Billing City:");
        String billingCity = scnr.nextLine();
        billingAddress.append(billingCity).append(", ");
        System.out.print("Billing State:");
        String billingState = scnr.nextLine();
        billingAddress.append(billingState).append(" ");
        System.out.print("Billing Zip:");
        int billingZip = Integer.parseInt(scnr.nextLine());
        billingAddress.append(billingZip).append("\n");

        System.out.print("Shipping Street:");
        String shippingStreet = scnr.nextLine();
        shippnigAdress.append(shippingStreet).append("\n");
        System.out.print("Shipping City:");
        String shippingCity = scnr.nextLine();
        shippnigAdress.append(shippingCity).append(", ");
        System.out.print("Shipping State:");
        String shippingState = scnr.nextLine();
        shippnigAdress.append(shippingState).append(" ");
        System.out.print("Shipping Zip:");
        int shippingZip = Integer.parseInt(scnr.nextLine());
        shippnigAdress.append(shippingZip);

        System.out.println(name + "\nBilling Address: \n" + billingAddress.toString() + "\nShipping Address: \n" + shippnigAdress.toString());

    }
}