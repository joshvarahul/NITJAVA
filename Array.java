
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[]arr=new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=scanner.nextInt();
        }
        int[] arr1 = {1, 2, 3, 4, 5};
       System.out.println(arr1[3]);//idhu print panum 4
       for(int i=0;i<arr1.length;i++){
           System.out.print(arr1[i]);
       }
    }
}
