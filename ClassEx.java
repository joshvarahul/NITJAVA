class Student{
    String name;
    int rollno;
    void sleep(){
        System.out.println("Sleeping");
    }
}

class ClassEx{
    public static void main(String[]args){
    Student student1=new Student();
    Student student2=new Student();
    student1.name="Rajagopalan";
    student1.rollno=12342324;
    student1.sleep();
    System.out.println(student1.name);
    System.out.println(student1.rollno);
    }
}