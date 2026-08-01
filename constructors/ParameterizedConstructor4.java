package OOP.constructors;
class Test2{
    String name;
    int age;

    // param const
    Test2(String name, int age){
        this.name = name;
        this.age = age;
    }
    // display method
    public void display(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class ParameterizedConstructor4 {
    public static void main(String[] args) {

        // obj creation pass values in constructor
        Test2 obj1= new Test2("Adil",21);
        obj1.display();

    }
}
