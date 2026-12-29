import java.util.*;

public class City {
    public static void main(String[] args) {
        HashMap<String, String> cities = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n1. Add City");
            System.out.println("2. Remove City");
            System.out.println("3. Search City");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter city: ");
                    String city = sc.nextLine();

                    System.out.print("Enter STD code: ");
                    String code = sc.nextLine();

                    if (cities.containsKey(city)) {
                        System.out.println("City already exists!");
                    } else {
                        cities.put(city, code);
                        System.out.println("City added!");
                    }
                    break;

                case 2:
                    System.out.print("Enter city to remove: ");
                    city = sc.nextLine();

                    if (cities.remove(city) != null)
                        System.out.println("City removed!");
                    else
                        System.out.println("City not found!");
                    break;

                case 3:
                    System.out.print("Enter city to search: ");
                    city = sc.nextLine();

                    if (cities.containsKey(city))
                        System.out.println("STD Code: " + cities.get(city));
                    else
                        System.out.println("City not found!");
                    break;

                case 4:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }

}
