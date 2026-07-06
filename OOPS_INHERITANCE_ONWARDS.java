public class OOPS_INHERITANCE_ONWARDS {
    public static void main(String[] args) {
        // Birds parrot = new Birds();
        // parrot.fly();

        // child c = new child();
        // c.eyebrows();

        // c.skincolour();

        // animal ani = new lion();

        // COMPLEX NUMBER*****
        Complex c1 = new Complex(2,0);
        Complex c2 = new Complex(0,2);

        Complex result1 = Complex.add(c1, c2); // refernce variable result called
        Complex result2 = Complex.sub(c1, c2);
        Complex result3 = Complex.multiply(c1, c2);

        result1.print();
        result2.print();
        result3.print();

    }

}

// class Animal{

// String name;

// void eats(){
// System.out.println("eats");
// }

// }

// class Mammal extends Animal{
// void fly(){
// System.out.println("can fly");
// }
// }
// class Birds extends Mammal{
// void beaks(){
// System.out.println("have beaks");
// }
// }

// HYBRID INHERITANCE
// class Animal {
// void eats(){
// System.out.println("eats");

// }
// }
// class fish extends Animal{
// void swim(){
// System.out.println("can swim");
// }
// }
// class bird extends Animal{
// void fly(){
// System.out.println("can fly");
// }
// }
// class mammal extends Animal{
// void walk(){
// System.out.println("can walk");
// }
// }

// MULTIPLE INHERITANCE (USING INTERFACE)

// IN THIS, WE ONLY WROTE THE METHODS ONCE IN CHILD CLASS AS, ALL OF THE METHODS
// WERE SAME IN BOTH INTERFACE.

// interface father{
// void eyebrows();
// void haircolour();
// void skincolour();

// }
// interface mother{
// void eyebrows();
// void haircolour();
// void skincolour();

// }

// class child implements father,mother{
// public void eyebrows(){
// System.out.println("long,and dark");
// }
// public void haircolour(){
// System.out.println("brownish-black");
// }
// public void skincolour(){
// System.out.println("brown");
// }
// }

// interface father{
// void eyebrows();

// }
// interface mother{

// void skincolour();

// }

// class child implements father,mother{
// public void eyebrows(){
// System.out.println("long,and dark");
// }

// public void skincolour(){
// System.out.println("brown");
// }
// }

// class animal{
// animal(){
// System.out.println("eats");
// }
// }
// class lion extends animal{
// lion(){
// System.out.println("roars");
// }
// }

class Complex {
    int real;
    int img;

    public Complex(int real, int img) { // constructor => we again initialised the parameters inside the constructor
                                 // bcz, every parameter MUST HAVE A TYPE*
        this.real = real;
        this.img = img;

    }
    // now , we will make functions for each one.

    public static Complex add(Complex c1, Complex c2) {
        Complex result = new Complex(0, 0);
        result.real = c1.real + c2.real;
        result.img = c1.img + c2.img;
        return result;
    }

    public static Complex sub(Complex c1, Complex c2) {
        Complex result = new Complex(0, 0);
        result.real = c1.real - c2.real;
        result.img = c1.img - c2.img;
        return result;
    }

    public static Complex multiply(Complex c1, Complex c2) {
        Complex result = new Complex(0, 0);
        result.real = (c1.real * c2.real - c1.img * c2.img);
        result.img = (c1.real * c2.img + c2.real * c1.img);
        return result;
    }

    void print() {
        System.out.println(this.real + " " + this.img + "i");
    }

}
