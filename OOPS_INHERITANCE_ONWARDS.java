public class OOPS_INHERITANCE_ONWARDS {
    public static void main(String[] args) {
Birds parrot = new Birds();
parrot.fly();

        
    }
    

}

class Animal{

    String name;

    void eats(){
        System.out.println("eats");
    }


}

class Mammal extends Animal{
    void fly(){
        System.out.println("can fly");
    }
}
class Birds extends Mammal{
    void beaks(){
        System.out.println("have beaks");
    }
}
