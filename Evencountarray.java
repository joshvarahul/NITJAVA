import java.util.Scanner;
public class Evencountarray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[5]; 
        for(int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }
        int evenCount = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0) {
                evenCount++;
            }
        }
        System.out.println("Count of even numbers in the array: " + evenCount);
    }
}
