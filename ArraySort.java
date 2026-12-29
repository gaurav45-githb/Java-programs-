import java.util.Scanner;
import java.util.Arrays;

public class ArraySort{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of an Array : ");
        int n = sc.nextInt();

        int a[] = new int[n];
        int sum = 0;

        System.out.println("Enter Array Elements : ");
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
            sum += a[i];

        }

        Arrays.sort(a);
        System.out.println("Array Element in Sorted Order : ");
        for(int i = 0; i < n; i++){
           System.out.println(a[i]);
        }
        
    }
}