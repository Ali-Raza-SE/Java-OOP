package OOP.polymorphism;

/*
polymorphism is a paradigm in which a method of behaviors
types
1. compile time - fucntion overloading
2. run time - function overriding

1. compile time
in this type of polymorphism the function has more than one occurences with same name but
a. different parameters and numbers of parameters (cant have even same numbers and type of params)
b. different return types
c. maybe different access modifier
 */
class Stud{
    String name;
    int roll;
    int age;

    // display method
    public void display(String name){
        System.out.println(this.name=name);
    }

    // same method with param difference
    public void display(int roll, int age){
        System.out.println(this.roll=roll);
        System.out.println(this.age= age);
    }

    // same method
    public void display(int age){
        System.out.println(this.age=age);
    }

    public void display(String name, int roll, int age){

        System.out.println(this.name=name);

        System.out.println(this.roll= roll);

        System.out.println(this.age= age);
    }
}

public class Polymorphism_compile_time_6 {
    public static void main(String[] args) {
        Stud st1 = new Stud();
        st1.display("ALI",11,21);

    }
}
