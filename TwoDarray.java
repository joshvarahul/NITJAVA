//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n=sc.nextInt();
//         int c=sc.nextInt();
//         int [][]arr=new int[n][c];
//         for(int i=0;i<n;i++){
//             for(int j=0;j<c;j++){
//                 int sum=0;
//                 sum+=arr[i][j];
//                 arr[i][j]=sc.nextInt();
//             }
//         }
        // for(int i=0;i<n;i++){
        //     int sum1=0;
        //     for(int j=0;j<c;j++){
        //         sum1+=arr[i][j];
        //         System.out.print(arr[i][j]+" ");
        //     }
        //     System.out.println(sum1);
        // }
//     }
// }
public class TwoDarray{
        public static void main(String[] args){
                int [][]arr={{1,2,3},{4,5,6},{7,8,9}};
                int rows=arr.length;
                int col=arr[0].length;
                for(int j=0;j<col;j++){
                        int sum=0;
                        for(int i=0;i<rows;i++){ 
                                sum+=arr[i][j];
                                System.out.print(arr[i][j]+" ");
                        }
                        System.out.println("Sum of col " + j + ": " + sum);
                }
        }
}