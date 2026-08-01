package OOP.inheritance;
/*
hierarchical
in this type one parent class is extended by multiple child classes
 */
class Song{
    void display(){
        System.out.println("General song category");
    }
}

class Classical extends Song{
    void classy(){
        System.out.println("this is classical way");
    }
}

class Pop extends Song{
    void popy(){
        System.out.println("popy is here");
    }
}

public class hierarchical_inheritance_10 {
    public static void main(String[] args) {

        Pop p = new Pop();
        p.popy();

        // parent
        p.display();

        // extend others as well
    }
}
