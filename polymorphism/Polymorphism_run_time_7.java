package OOP.polymorphism;
/*
run time polymorphism:
this type of polymorphism only exist the run time.
in this type the name and parameters of method are same and @override keyword is used
keypoints:
1. inheritance is mandatory (child class must extend the super class)
2. in method overriding the jvm checks the method in super-class if not peresent it will throw an error.
3.if the method is overridden then call goes to child class otherwise the parent/base/super class gets the call
4.
 */

class shape{
    void display(){
        System.out.println("Super class-method");
    }
}

class Square extends shape {
    @Override
    void display(){
        System.out.println("child class method called out !");
    }
}
public class Polymorphism_run_time_7 {

    public static void main(String[] args) {
        shape obj = new Square();

        // obj call
        obj.display();
    }
}
