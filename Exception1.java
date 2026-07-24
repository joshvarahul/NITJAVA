impor java.io.FileNotFoundException;
import java.io.FileReader;
class LowMarkException extends Exception{
    LowMarkException(String s){
        super("Failed");
    }
}

public class Exception1 {
    public static void main(String[] args)throws LowMarkException{
    int marks=20;
    if(marks<40){
           throw new LowMarkException("You are failed");
        }
    }
}
        // int marks=30;
        // try{
        // if(marks<40){
        //     throw new ArithmeticException("You are failed");
        // }
        // else{
        //     System.out.println("You are passed");
        // }
        // }
        // catch(ArithmeticException e){
        //     System.out.println(e.getMessage());
        // }
}
}
