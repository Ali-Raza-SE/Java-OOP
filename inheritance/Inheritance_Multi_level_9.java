package OOP.inheritance;
/*
multi-level inheritance:
Base class extended with child extended with sub-child
base -> child -> sub-child
 */

//Parent
class Vehical{
    void drive(){
        System.out.println("vehical is driven");
    }

}

//child
class Car extends Vehical{
    void type(){
        System.out.println("A car is a type of vehical");
    }
}
//subchild
class f1 extends Car{
    void speed(){
        System.out.println("Super Fastest Car is f1");
    }
}


public class Inheritance_Multi_level_9 {

    public static void main(String[] args) {

        f1 obj= new f1();

        // self method
        obj.speed();
        // parent method
        obj.type();
        // super parent
        obj.drive();

    }
}
