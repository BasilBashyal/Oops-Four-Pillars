package Inherit;

interface Mom{
    void Cooks();
    }

interface Father{
    void Beats();
}

class Rahul implements Mom,Father{
    @Override
   public void  Cooks(){
        System.out.println("MoM cooks good");
    }
    @Override
    public void Beats(){
        System.out.println("Father Beats bad");
    }


}
public class MultipleInheritances {
    public static void main(String[] args) {
        Rahul R=new Rahul();
        R.Beats();
        R.Cooks();
    }
}
//Compile TIme Polymorphism example