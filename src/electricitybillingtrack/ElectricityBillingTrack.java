/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package electricitybillingtrack;

/**
 *
 * @author Admin
 */

import java.util.Scanner;

class ElectricityBill {

    // Private variables (Encapsulation)
    private int meterNumber;
    private int customerNumber;
    private String customerAddress;
    private int lastMonthReading;
    private int presentMonthReading;
    private char category;
    private int numberOfUnits;
    private double energyUsageRate;
    private double billAmount;

    // Getters and Setters
    public void setMeterNumber(int meterNumber) {
        this.meterNumber = meterNumber;
    }

    public void setCustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public void setLastMonthReading(int lastMonthReading) {
        this.lastMonthReading = lastMonthReading;
    }

    public void setPresentMonthReading(int presentMonthReading) {
        this.presentMonthReading = presentMonthReading;
    }

    public void setCategory(char category) {
        this.category = category;
    }

    // Calculate units consumed
    public void calculateUnits() {
        numberOfUnits = presentMonthReading - lastMonthReading;
    }

    // Set rate based on category
    public void calculateRate() {
        switch (category) {
            case 'F':
                energyUsageRate = 3.5;
                break;
            case 'B':
                energyUsageRate = 5.0;
                break;
            case 'H':
                energyUsageRate = 6.5;
                break;
            default:
                energyUsageRate = 0;
        }
    }

    // Calculate bill amount
    public void calculateBill() {
        billAmount = numberOfUnits * energyUsageRate;
    }

    // Display bill details
    public void displayBill() {
        System.out.println("\n===== ELECTRICITY BILL =====");
        System.out.println("Meter Number     : " + meterNumber);
        System.out.println("Customer Number  : " + customerNumber);
        System.out.println("Address          : " + customerAddress);
        System.out.println("Category         : " + category);
        System.out.println("Units Consumed   : " + numberOfUnits);
        System.out.println("Rate per Unit    : ₹" + energyUsageRate);
        System.out.println("Bill Amount (BA) : ₹" + billAmount);
    }
}

public class ElectricityBillingTrack {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ElectricityBill bill = new ElectricityBill();

        System.out.print("Enter Meter Number (MNO): ");
        bill.setMeterNumber(sc.nextInt());

        System.out.print("Enter Customer Number (CNO): ");
        bill.setCustomerNumber(sc.nextInt());
        sc.nextLine(); // consume newline

        System.out.print("Enter Customer Address (CAD): ");
        bill.setCustomerAddress(sc.nextLine());

        System.out.print("Enter Last Month Reading (LMR): ");
        bill.setLastMonthReading(sc.nextInt());

        System.out.print("Enter Present Month Reading (PMR): ");
        bill.setPresentMonthReading(sc.nextInt());

        System.out.print("Enter Category (F/B/H): ");
        bill.setCategory(sc.next().toUpperCase().charAt(0));

        bill.calculateUnits();
        bill.calculateRate();
        bill.calculateBill();
        bill.displayBill();

        sc.close();
    }
}