class Veh{
    int wheels=4;
}
class Car extends Veh{
    void display(){
        System.out.println(super.wheels);
    }
}
public class Super {
    public static void main(String[] args){
        Car c1=new Car();
        c1.display();
    
    }
}
