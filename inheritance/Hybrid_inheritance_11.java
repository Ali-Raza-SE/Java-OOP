//package OOP;
///*
//hybrid is combination of mutli_level and heirarchical
//
// */
//
//// Parent class
//class Animal {
//    void eat() {
//        System.out.println("Animal is eating");
//    }
//}
//
//// Hierarchical Inheritance: Dog and Cat extend Animal
//class Dog extends Animal {
//    void bark() {
//        System.out.println("Dog is barking");
//    }
//}
//
//class Cat extends Animal {
//    void meow() {
//        System.out.println("Cat is meowing");
//    }
//}
//
//// Interface for additional behavior
//interface Pet {
//    void play();
//}
//
//// Hybrid combination: Labrador extends Dog (single inheritance) and implements Pet (multiple inheritance via interface)
//class Labrador extends Dog implements Pet {
//    void fetch() {
//        System.out.println("Labrador is fetching");
//    }
//
//    @Override
//    public void play() {
//        System.out.println("Labrador is playing with a ball");
//    }
//}
//
//
//public class Hybrid_inheritance_11 {
//    public static void main(String[] args) {
//        Labrador myLabrador = new Labrador();
//        myLabrador.eat();   // Inherited from Animal
//        myLabrador.bark();  // Inherited from Dog
//        myLabrador.fetch(); // Specific to Labrador
//        myLabrador.play();  // Implemented from Pet interface
//    }
//}
