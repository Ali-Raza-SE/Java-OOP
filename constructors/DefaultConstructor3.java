package OOP.constructors;


class Test{
    String name;
    int age;

    public void display(){
        System.out.println("name :"+this.name);
        System.out.println("age :"+this.name);
    }

    // default constructor
    Test(){
        System.out.println("Default constructor called ...");
    }
}
public class DefaultConstructor3 {
    public static void main(String[] args) {
        Test t1 = new Test();
        t1.name="Ahmed";
        t1.age= 21;
        t1.display();
    }

}
