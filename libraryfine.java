// Name: Arnold Abara 
//J77-11173-2024
//Library fine
import java.util.Scanner;

public class Libraryfinecalculation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int bookID;
        System.out.print("Please enter your bookID: ");
        bookID = scanner.nextInt();

        int Duedate;
        System.out.print("Please enter your due date (day): ");
        Duedate = scanner.nextInt();

        int Returnedate;
        System.out.print("Please enter your return date (day): ");
        Returnedate = scanner.nextInt();

        int overdue = Returnedate - Duedate;
        int fine;
        int finerate;

        if (overdue > 0 && overdue <= 7) {   // up to 7 days late
            finerate = 20;
            fine = overdue * finerate;
            System.out.println("Your fine rate is " + finerate + " * " + overdue);
            System.out.println("Your fine is " + fine + " Kshs");
        } 
        else if (overdue > 7) {  // more than 7 days late
            finerate = 50;
            fine = overdue * finerate;
            System.out.println("Your fine rate is " + finerate + " * " + overdue);
            System.out.println("Your fine is " + fine + " Kshs");
        } 
        else {  // no fine
            System.out.println("Welcome to the library fine management system.");
            System.out.println("You do not have a fine!");
        }

        System.out.println("\nSummary:");
        System.out.println("Your bookID is " + bookID);
        System.out.println("Your due date was " + Duedate);
        System.out.println("Your return date was " + Returnedate);
        System.out.println("Your days overdue is " + overdue);

        scanner.close();
    }
}
