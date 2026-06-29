public class OOPS_TILL_CONSTRUCTORS {
    public static void main(String[] args) {
        // Pencil P1 = new Pencil(); // here inside main func., we created a new memory
        // location for class => pencil.
        // P1.Setname("Apsara");
        // P1.setlength(15);
        // P1.settip(5);
        // System.out.println(P1.getname());
        // System.out.println(P1.getlength());
        // System.out.println(P1.gettip());

        // for class bankacc.
        // BankAccount b1 = new BankAccount(); // created space in memory.
        // b1.username = "damodar";
        // // b1.password = " 12345"; // we can't access password , but can only change
        // it. (AS IT IN IN PRIVATE ACCESS MODIFIER.)
        // b1.setpass("12345");
        // System.out.println(b1.getpassword()); //BUT HERE, WE DID ACCESS THE PASSWORD
        // BY GETTERS***

        // ACCESSING THE CLASS USING INITIALISED CONSTRUCTORS
        // Student s1 = new Student();
        // Student s2 = new Student("my name is billu");
        // System.out.println(s2.name);
        // Student s3 = new Student(47);
        // System.out.println(s3.enrollroll);

        // COPY CONSTRUCTORS*****
        Student s1 = new Student();
        s1.name = "Priyanka";
        s1.roll = 47;
        s1.marks[0] = 25;
        s1.marks[1] = 50;
        s1.marks[2] = 60;
        s1.marks[3] = 70;

        // System.out.println(s1.name);
        // System.out.println(s1.roll);

        Student s2 = new Student(s1); // IN THIS LINE OUR COPY IS DONE***
        System.out.println(s2.name);
        System.out.println(s2.roll);

        s1.marks[0] = 35;
        for (int i = 0; i < 4; i++) {
            System.out.println(s2.marks[i]);
        }

    }

}

// class Pencil { // here , we are making a BLUEPRINT of class => PENCIL.

// String name ; // both of these are "properties/ attributes" inside the CLASS
// PENCIL.
// int length;
// int tip;

// private String name ; // both of these are "properties/ attributes" inside
// the CLASS PENCIL.
// private int length;
// private int tip;

// all of the below are "functions" of this class.
// the "set" -> are setters(used to set the property)
// the "get" -> are getters(used to get/ access the property)
// both are used to access the properties of the class.

// String getname(){
// return this.name ;
// }
// int getlength(){
// return this.length;
// }
// int gettip(){
// return this.tip;
// }
// void Setname(String newname){
// this.name = newname;
// }
// void setlength(int newlength){
// this.length = newlength;
// }
// void settip(int newtip){
// this.tip = newtip;
// }
// }

// class BankAccount {
// public String username;
// private String password;
// void setusername(String newuser){
// this.username = newuser;
// }
// String getpassword(){

// return this.password;
// }
// void setpass(String newpassword){
// this.password = newpassword;
// }

// }

// CONSTRUCTORS
// class Student{
// String name;
// int enrollroll;

// Student(){ //non - parameterised constructors(DIRECT PRINT)
// System.out.println("Priyanka");

// }
// Student(String name){ // parameterised constructors.
// this.name = name;
// }
// Student(int enrollroll){
// this.enrollroll = enrollroll;
// }

// }

// COPY CONSTRUCTORS*****
class Student {
    String name;
    int roll;
    int marks[];

    Student() {
        marks = new int[4];

    }

    // Student(Student s1){ // SHALLOW COPY CONSTRUCTOR => WHERE, CHANGES REFLECT.*
    // this.name = s1.name;
    // this.roll = s1.roll;
    // marks = new int[4];
    // this.marks = s1.marks;
    // }

    Student(Student s1) {// DEEP COPY CONSTRUCTOR => WHERE, CHANGES DON'T REFLECT.*
        this.name = s1.name;
        this.roll = s1.roll;
        marks = new int[4];

        // here , we will directly print the marks by loop

        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = s1.marks[i];
        }
    }

    void setname(String name) {
        this.name = name;
        marks = new int[4];
    }

    void setroll(int roll) {
        this.roll = roll;
        marks = new int[4];
    }
}
