import java.util.Scanner;
public class averagevalofevennothatdivbythree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[6]; 
        for(int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }
        int sum = 0;
        int count = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0 && arr[i] % 3 != 0) {
                sum += arr[i];
                count++;
            }
        }
        if(count > 0) {
            double average = (double) sum / count;
            System.out.println("Average of even numbers not divisible by 3: " + average);
        } else {
            System.out.println("No even numbers not divisible by 3 found in the array.");
        }
    }
}
