//Multilevel Inheritance

package Inherit;
/*Inheritance is the process by which one class (called the child or subclass) can acquire the properties and behaviors (i.e., fields and methods) of another class (called the parent or superclass).
It supports the "reusability" feature of object-oriented programming.*/
class Animal{
    public void eats(){
        System.out.println("Animla is capable of eating");
    }
}
class Dogs extends Animal{
    public void Barks(){
        System.out.println("Dogs Are Capable of Barking");
    }
    //Since your Parent and Child classes are only used in the same file, there's no need to make them public.
}
class Dinesh extends Dogs{
    public void bakbak(){
        System.out.println("Dinesh Is Capablle of BakBak");
    }
}

public class MainInht {
    public static void main(String[] args) {
        Dinesh RD=new Dinesh();
        RD.bakbak();
        RD.eats();
        RD.Barks();


    }
}

//Hierical Inheritance : Multiple child classes inherit from the same parent
// class.

// Multiple Inheritance: Java does not support multiple inheritance with
// classes directly
// (to avoid ambiguity, like the Diamond Problem).