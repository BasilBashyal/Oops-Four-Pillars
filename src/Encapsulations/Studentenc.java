package Encapsulations;
/*Encapsulation is process of hiding the data so limited sources can
access the data necessary parts are only shown*/

public class Studentenc {
    private String Name;
    private int Age;

    public String getName(){
        return Name;

    }
    public void setName(String newName){
        this.Name = newName;
    }

    public int getAge(){
        return Age;

    }
    public void setAge(int newAge){
        if(newAge>0){
           this.Age=newAge;
        }
    }
}
