public class Reverseinteger {
    public static void main(String[] args) {
        int num = 12345; // Example integer to reverse
        int reversed = 0;

        while(num != 0) {
            int digit = num % 10; // Get the last digit
            reversed = reversed * 10 + digit; // Append digit to reversed number
            num /= 10; // Remove the last digit from num
        }

        System.out.println("Reversed integer: " + reversed);
    }
}
