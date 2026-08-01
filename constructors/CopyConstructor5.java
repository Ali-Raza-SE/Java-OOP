package OOP.constructors;
class MyClass{
    String name;
    int age;

    public void display(){
        System.out.println(this.name);
        System.out.println(this.age);
    }

    //param const
    MyClass(String name, int age){
        this.name= name;
        this.age= age;
    }

    // copy const
    MyClass(MyClass obj1){
        this.name= obj1.name;
        this.age= obj1.age;

    }

}
public class CopyConstructor5 {
    public static void main(String[] args) {
        // object 1
        MyClass obj1= new MyClass("khaleeq",11);

        // obj1 display
        obj1.display();

        // obj2 pass obj1
        MyClass obj2 = new MyClass(obj1);

        //obj2 details display
        obj2.display();
    }
}
