// class Box<T>{
//     T value;
//     public void set(T value){
//         this .value=value;
//     }
//     T get(){
//         return value;
//     }
// }

// class Generics{
//     public static void main(String[] args) {
//        Box <String> b = new Box();
//        b.set("Hello");
//        String s=b.get();
//     }
//     return String;
// }
class Box <T>{
    T value;
    public void set(T v){
        value = v;
    }
    public T get(){
        return value;
    }
}
