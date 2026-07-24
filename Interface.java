interface flyable{
    int a=100;
    void fly();
}
interface movable{
    void fly();
}
class bird implements flyable{
    public void fly(){
        System.out.println("Birds can fly");
    }
}
class aeroplane implements flyable,movable{
    public void fly(){
        System.out.println("Plane can fly");
    }
}

public class Interface {
    public static void main(String[] args) {
        bird b=new bird();
        b.fly();
        System.out.println(b.a);  
        aeroplane a=new aeroplane ();
        a.fly();

    }
}
