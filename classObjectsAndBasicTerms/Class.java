package OOP.classObjectsAndBasicTerms;

/* important terms
*  1. what is class ?
* A class is a blueprint to create objects
* 2. what is object?
* an object is an instance of a class
* 3. what are dataMembers of a class?
* Data members are variables or fields of a class that tell attributes of an object
* 4. what are Member functions?
* Member functions are methods inside any class which displays the behavior of an object
* 5. how to create an object of class?
* for example we have a class named as Pen , the following method is used to create objects
*  Pen(ClassName) p1(ObjectName) = new (keyword) Pen()(Constructor);
* here:
* 6. What is new Keyword and how it is used?
* new keyword allocates space in memory for p1 object
* Pen() is constructor:
* 7. What is constructor?
* a constructor is a method with exactly same name as class but used to instantiate objects
* a constructor does not have any type and return type.
* 8. types of constructors
* 1. default - non parameterized
* 2. parameterized
* 3. copy constructor
*8. does java has destructors ?
* java has by default garbage collectors which dispose off unused objects and variables, so we dont need to do that
*
* */
class Pen{
    // data members
    String name = "fountain PEN";
    String color ="red";

    // member function
    public void info(){
        System.out.println("Name: "+name+"\n"+"Color:"+color);
    }
}
public class Class {
    public static void main(String[] args) {

        // creating objects

        Pen p = new Pen();

        // ACCESS data member access using member function
        p.info();

        // modify data members
        p.name= "DUX";
        p.color="YELLOW";

        p.info();

    }
}
