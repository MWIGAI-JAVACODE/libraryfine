//Name:Jentrix Mwigai
//Reg No: J77-11431-2024
//Description: A program to compute the library fine
import java.util.Scanner;

public class LibraryFine {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Book ID: ");
        String bookID = in.nextLine();

        System.out.print("Enter due day: ");
        int dueDay = in.nextInt();
        System.out.print("Enter due month (1-12): ");
        int dueMonth = in.nextInt();
        System.out.print("Enter due year: ");
        int dueYear = in.nextInt();

        System.out.print("Enter return day: ");
        int retDay = in.nextInt();
        System.out.print("Enter return month (1-12): ");
        int retMonth = in.nextInt();
        System.out.print("Enter return year: ");
        int retYear = in.nextInt();

        int dueTotalDays = dueYear * 365 + dueMonth * 30 + dueDay;
        int retTotalDays = retYear * 365 + retMonth * 30 + retDay;

        int lateDays = retTotalDays - dueTotalDays;
        if (lateDays < 0) lateDays = 0; // not late

        int rate;
        if (lateDays == 0) {
            rate = 0;
        } else if (lateDays <= 7) {
            rate = 20;
        } else if (lateDays <= 14) {
            rate = 50;
        } else {
            rate = 100;
        }

        int fine = lateDays * rate;

        System.out.println("\n--- Library Fine Details ---");
        System.out.println("Book ID: " + bookID);
        System.out.println("Due Date: " + dueDay + "/" + dueMonth + "/" + dueYear);
        System.out.println("Return Date: " + retDay + "/" + retMonth + "/" + retYear);
        System.out.println("Days Late: " + lateDays);
        System.out.println("Rate per Day: " + rate);
        System.out.println("Total Fine: " + fine);

     
    }
}

