
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        FileOrganizer organizer = new FileOrganizer();

        System.out.println("===== JAVA FILE ORGANIZER =====");

        System.out.print("Enter folder path: ");

        String path = scanner.nextLine();

        System.out.println("\nOrganizing files...\n");

        organizer.organizeFiles(path);

        scanner.close();
    }
}
