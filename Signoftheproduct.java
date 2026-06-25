public class Signoftheproduct {
    public static void main(String[] args) {
        int[] arr = {1, -2, -3, 4}; // Example array
        int negativeCount = 0;

        for(int num : arr) {
            if(num < 0) {
                negativeCount++; // Count negative numbers
            }
        }

        if(negativeCount % 2 == 0) {
            System.out.println("The sign of the product is: +");
        } else {
            System.out.println("The sign of the product is: -");
        }
    }
}
