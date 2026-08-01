package OOP.classObjectsAndBasicTerms;

/*
* this keyword is used as reference variable which stores method calling object details
*
* */
class Student{
     String name = "Ali Raza";
     int roll= 1234;
     int age = 26;

     public void StudentInfo(){
         System.out.println(this.name);
         System.out.println(this.roll);
         System.out.println(this.age);
     }

}
public class ThisKeyword2 {
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name="Ali Hamza";
        s1.age= 22;
        s1.roll= 1212;
        s1.StudentInfo();
    }
}
