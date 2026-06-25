
import java.util.Scanner;

public class Missingnumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements of the array:");
        for(int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int n = arr.length + 1; // Total numbers including the missing one
        int totalSum = n * (n + 1) / 2; // Sum of first n natural numbers
        int arraySum = 0;

        for(int num : arr) {
            arraySum += num; // Calculate the sum of the array elements
        }

        int missingNumber = totalSum - arraySum; // Find the missing number
        System.out.println("The missing number is: " + missingNumber);
    }
}
