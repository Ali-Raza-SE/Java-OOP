package OOP.classObjectsAndBasicTerms;
/*
1. Static keyword is part of a class but not of any object
2. we can make any method or variable static with the help of static keyword
3. we don't need to create any object to access static method
4. Accessing method: Class.StaticMethodName

 */
class student {
    String name;
  static String schoolName; // As school name is same for every student so we make it static

    public void display(){
        System.out.println(schoolName);
    }
}
public class StaticKeyword {
    public static void main(String[] args) {
        // access through class name
        student.schoolName = "GPS";

        student obj = new student();

        obj.display();
    }
}
