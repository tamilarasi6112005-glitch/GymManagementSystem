package com.gym;

import com.gym.model.*;
import com.gym.service.GymService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GymService service = new GymService();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Member");
            System.out.println("2. Add Trainer");
            System.out.println("3. Record Payment");
            System.out.println("4. Mark Attendance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Member Name: ");
                    String mName = sc.nextLine();

                    System.out.print("Enter Membership Type: ");
                    String type = sc.nextLine();

                    Member m = new Member(mId, mName, type);
                    service.registerMember(m);
                    break;

                case 2:
                    System.out.print("Enter Trainer ID: ");
                    int tId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Trainer Name: ");
                    String tName = sc.nextLine();

                    System.out.print("Enter Specialty: ");
                    String specialty = sc.nextLine();

                    Trainer t = new Trainer(tId, tName, specialty);
                    service.addTrainer(t);
                    break;

                case 3:
                    System.out.print("Enter Payment ID: ");
                    int pId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int memId = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    Payment p = new Payment(pId, memId, amount);
                    service.recordPayment(p);
                    break;

                case 4:
                    System.out.print("Enter Attendance ID: ");
                    int aId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    Attendance a = new Attendance(aId, memberId, date);
                    service.markAttendance(a);
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}