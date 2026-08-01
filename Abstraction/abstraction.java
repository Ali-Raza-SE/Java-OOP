package OOP.Abstraction;
/*
An abstraction is a process in which we show the necessary details
and hide the implementation

banefits
1. Separation of concerns
2. user is restricted to face complications
3. security
4. enhancement

important points
abstract is an imaginary thing which is not a part of reality
abstract keyword: is used to make a method or class an abstract.
an abstract method: is a method without the body

types
1. class abstraction -- class with abstract keyword
2. interface abstraction -- interfaces with abstract keyword

class abstraction
1. we cannot create object of abstract class but we can create reference variable
2. it may or may not contain abstract methods
3. it can have abstract and non-abstract methods
4. to use an abstract class we extend it through the sub classes
5. if a class is partially implemented (functionality is missing or to be added) we make it abstract

 */


abstract class Animal {
    public abstract void sound();
}

class Dog extends Animal{
    public void sound(){
        System.out.println("The Dog Barks");
    }
}

class Lion extends Animal{
    public void sound(){
        System.out.println("The Lion Roars");
    }
}

public class abstraction {
    public static void main(String[] args) {
        // reference variable using child (dog) classes
        Animal obj = new Dog();
        obj.sound();

        // again
        Animal obj2 =new Lion();
        obj2.sound();

    }
}
