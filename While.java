import java.util.Scanner;
public class While {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int i = scanner.nextInt();
        int sum=0;
        while (i>0) {
            sum += i % 10;
            i /= 10;
        }
        System.out.println(sum);
    }
}