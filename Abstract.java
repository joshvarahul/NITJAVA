abstract class  animal{//abstract class contains abstract method and non-abstract method
    abstract void sound();//abstract method
    void sleep(){//normal method
        System.out.println("Animal is sleeping");
    }
}

class dog extends animal{
    void  sound(){
        System.out.println("Dog  Barks");
    }
    
}
class Abstract{
    public static void main(String[] args) {
        dog d = new dog();
        d.sound();
        d.sleep();
    }
}