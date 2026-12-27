public class Student {
    String name;
    int age;
    Student(String name,int age){
        this.name=name;
        this.age=age;
    }
    void Display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
    public static void main(String[]args){
        Student s1=new Student("Akshaya",24);
        Student s2=new Student("Akhila",24);
        s1.Display();           
        s2.Display();
    }

}
