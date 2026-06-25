public class Linearsearch {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50}; // Example array
        int target = 30; // Element to search for
        boolean found = false;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                found = true;
                System.out.println("Element " + target + " found at index: " + i);
                break;
            }
        }

        if(!found) {
            System.out.println("Element " + target + " not found in the array.");
        }
    }        
}
