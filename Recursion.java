// public class Recursion {
//     static void print(int n){
//         if(n==0){
//             return;
//         }
//         print(n-1);
//         System.out.println(n);
        
//     }

//     public static void main(String[] args) {
//         print(5);
//     }
// }

// public class Recursion{
//     static int fact(int n){
//         if(n==1){
//             return 1;
//         }
//         return n*fact(n-1);
//     }

//     public static void main(String[] args) {
//         System.out.println(fact(5));
//     }
// }
public class Recursion{
    static int even(int n){
        if(n<2){
            return;
        }
        if(n%2==0){
            System.out.println(n + "");
            even(n-1);
        }else{
            even(n-1);
        }
       
     }
      public static void main(String[] args){
            even(7);
    }
}