import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class FileOP {
    public static void main(String[] args) throws Exception {

        if (args.length == 0) {
            System.out.println("Please provide file name!");
            return;
        }

        String file = args[0];
        String line;

        ArrayList<String> list = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(file));

        while ((line = br.readLine()) != null) {
            list.add(line);
        }

        br.close();

        Scanner sc = new Scanner(System.in);

        int choice, pos;

        do {
            System.out.println("\n1. Insert line");
            System.out.println("2. Delete line");
            System.out.println("3. Append line");
            System.out.println("4. Modify line");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    sc.nextLine();

                    if (pos < 1 || pos > list.size() + 1) {
                        System.out.println("Invalid position!");
                        break;
                    }

                    System.out.print("Enter Line: ");
                    line = sc.nextLine();

                    list.add(pos - 1, line);
                    System.out.println("Line Inserted!");
                    break;

                case 2:
                    System.out.print("Enter position to delete: ");
                    pos = sc.nextInt();
                    sc.nextLine();

                    if (pos < 1 || pos > list.size()) {
                        System.out.println("Invalid position!");
                        break;
                    }

                    list.remove(pos - 1);
                    System.out.println("Line Deleted!");
                    break;

                case 3:
                    System.out.print("Enter Line: ");
                    line = sc.nextLine();

                    list.add(line);
                    System.out.println("Line Appended!");
                    break;

                case 4:
                    System.out.print("Enter Line position: ");
                    pos = sc.nextInt();
                    sc.nextLine();

                    if (pos < 1 || pos > list.size()) {
                        System.out.println("Invalid position!");
                        break;
                    }

                    System.out.print("Enter New Line: ");
                    line = sc.nextLine();

                    list.set(pos - 1, line);
                    System.out.println("Line Modified!");
                    break;

                case 5:
                    BufferedWriter bw = new BufferedWriter(new FileWriter(file));

                    for (String s : list) {
                        bw.write(s);
                        bw.newLine();
                    }

                    bw.close();

                    System.out.println("File Saved Successfully!");
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }

}