package OOP.inheritance;
/*
inheritance :
is a process in which child (sub) classes inherit properties and behaviors from parent (base) classes
types
1. single level (is a relationship)- one parent one child class
2. multi level - base extended with child and child extended with sub-child
3. hierarchical level - one parent class extended by multiple child classes
4. hybrid - a hybrid is a combination of all three types with additional changes like interfaces implementation etc
5. interfaces
 */

class Animal{
    void eat(){
        System.out.println("Animal eats something");
    }
}
class Dog extends Animal{
     void barks(){
        System.out.println("Dog barks");
    }
}

public class inheritance_8_Single_inheritance {
    public static void main(String[] args) {
        Dog dg = new Dog();

// calling child behaviors
        dg.barks(); //child class method
        dg.eat(); // parent class method
    }

}
