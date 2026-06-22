
import java.util.Scanner;

public class Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        if(i>0){
            System.out.println("i is Positive");
        }
        else if(i<0){
            System.out.println("i is Negative");
        }
        else{
            System.out.println("i is zero");
        }

    }
}