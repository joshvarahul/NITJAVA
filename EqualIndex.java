public class EqualIndex{
    public static void main(String[] args){
        int []arr={1, 3, 5, 2, 2};
        int totalsum=0;
        for(int num:arr){
            totalsum+=num;
        }
        int leftsum=0;
        for(int i=0; i<arr.length; i++){
            totalsum-=arr[i];
            if(totalsum==leftsum){
                System.out.println(i);
                break;
            }
            leftsum+=arr[i];
        }
    }
}