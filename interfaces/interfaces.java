package OOP.interfaces;

/*
    An interface is like a class which only contains abstract methods.
    what is abstract method ?
    an abstract method is a method which only contains declaration -without body
    Example: public abstract MyMethod();
    how the interface is used in (sub) classes or interfaces?
    With the help of Implements Keyword

    points
    1. interface methods are by default public and abstract
    interface client {
    void display(); // void is by default public and abstract
    }
    2. interface methods are by default public static final
    which means you can not change

    3. interface methods must be overridden in implementing class
    4. interface is nothing but deals between client and developers
    5. for object creation process we use Interface-name object-name = new implementing-class-constructor();

    uses
    1. abstraction
    2. multiple-polymorphism
     */


// Interface declaration
interface Animal {
    void sound();  // abstract method - public abstract
    void eat();    // abstract method - public abstract
}

// Class implementing interface
class Dog implements Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
    public void eat() {
        System.out.println("Dog eats bones");
    }
}

// Another class implementing same interface
class Cat implements Animal {
    public void sound() {
        System.out.println("Cat meows");
    }
    public void eat() {
        System.out.println("Cat eats fish");
    }
}

// Main class

public class interfaces {

    public static void main(String[] args) {
        Animal a1 = new Dog();  // polymorphism
        Animal a2 = new Cat();

        a1.sound();
        a1.eat();

        a2.sound();
        a2.eat();
    }
}
