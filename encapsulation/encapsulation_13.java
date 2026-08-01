package OOP.encapsulation;
/*
Encapsulation in Java is a fundamental principle of Object-Oriented Programming (OOP) that involves bundling
data (variables) and the methods that operate on that data into a single unit, known as a class. It aims to achieve
data hiding and control access to the internal state of an object.

key topics
package : folder which contains relevant files code to make it more managable and organized
access modifiers: keywords which represent the accessibility of class/method/variables
1. default (not required to specify): accessible within package
2. public : access for everywhere
3. private : accessible only inside the class not visible for outsiders
4. protected : accessible within package and sub-classes
 */

    class Persons {
    private String name; // Private field
    private int age;     // Private field

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age with validation
    public void setAge(int age) {
        if (age > 0) { // Basic validation
            this.age = age;
        } else {
            System.out.println("Age cannot be negative.");
        }
    }
}
public class encapsulation_13 {
    public static void main(String[] args) {
        Persons p = new Persons();
        p.setName("Ali Hamza");
        p.setAge(22);
        System.out.println(p.getAge());
        System.out.println(p.getName());
    }
}
