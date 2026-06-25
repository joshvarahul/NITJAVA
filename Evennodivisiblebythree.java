import java.util.Scanner;
public class Evennodivisiblebythree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[6]; 
        for(int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }
        int count = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0 && arr[i] % 3 == 0) {
                count++;
            }
        }
        System.out.println("Count of even numbers divisible by 3 in the array: " + count);
    }
    public static void average(int[] arr) {
        int sum = 0;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = (double) sum / arr.length;
        System.out.println("Average of array elements: " + average);
    }
}
