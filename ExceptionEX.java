public class ExceptionEX {
    public static void main(String [] args){
        System.out.println("Program started");
        try {
            int arr[]={1,2,3,4,5};
             System.out.println(arr[7]); 
            int result=10/0;
             System.out.println(result);
             
        } 
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("FROM FINALLY BLOCK");
        }
        
        System.out.println("Program Ended");
    }
}
