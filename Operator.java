public class Operator {
    public static void main(String[] args) {
        int i = 5;
        int j=7;
        //logical operator
        System.out.println(i>1 && i<20);
        System.out.println(i>1 || i<20);
        //logical not operator
        boolean b = true;
        System.out.println(!b);
        System.out.println(i);
        //increment and decrement operator
        System.out.println(i++ + ++i);
        System.out.println(i-- - --i);
        //bitwise operator
        System.out.println(i & j);
        System.out.println(i | j);
        //xor operator
        System.out.println(i ^ j);
        //not operator
        System.out.println(~i);
        //shift operator
        System.out.println(i << 2);//left shift
        System.out.println(i >> 2);//right shift
        //conditional statement
        if(i>j){
            System.out.println("i is greater than j");
        }
        else if(i<j){
            System.out.println("i is less than j");
        }
        else{
            System.out.println("i is equal to j");
        }
    }
}