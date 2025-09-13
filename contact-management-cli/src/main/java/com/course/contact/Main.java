package com.course.contact;

import com.course.contact.controllers.ContactController;

import java.util.Scanner;

public class Main
{
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args)
    {
        ContactController controller = new ContactController();
        int option;

        do
        {
            System.out.print("""
                    CONTACT MANAGEMENT SYSTEM
                    =========================
                    1. Add contact
                    2. Get contact
                    3. Get all contacts
                    4. Update contact
                    5. Delete contact
                    6. Search contact
                    7. Export to Csv
                    8. Exit
                    =========================
                    Enter option:\s""");


            while (!scanner.hasNextInt())
            {
                System.out.print("Please enter a valid option: ");
                scanner.next();
            }

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option)
            {
                case 1 -> controller.create();
                case 2 -> controller.get();
                case 3 -> controller.getAll();
                case 4 -> controller.update();
                case 5 -> controller.delete();
                case 6 -> controller.search();
                case 7 -> controller.exportToCsv();
                default -> System.out.println("Invalid option!");
            }
        } while (option != 8);

        scanner.close();
    }
}
