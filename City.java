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
                    System.out.println("Enter code : ");
                    String code = sc.nextLine();

                    System.out.println("Enter City : ");
                    String city = sc.nextLine();

                    if(cities.containsKey(city))
                        System.out.println("City Alredy Present");
                    else
                        cities.put(city, code);

                    System.out.println(cities);
                    break;

                case 2:
                    System.out.println("Enter City : ");
                    city = sc.nextLine();

                    cities.remove(city);

                    break;

                case 3:
                    System.out.println("Enter City : ");
                    city = sc.nextLine();

                    if (cities.containsKey(city))
                        System.out.println("STD Code: " + cities.get(city));
                    else
                        System.out.println("City not found!");

                    break;

                default:
                    System.out.println("Invalid Choice ");
                    break;
            }

        } while (choice != 4);
    }
}
