class Vehicle{
void Vehicle(){
System.out.println("This is a vehicle");
}

}
class Car extends Vehicle{
void Car(){
System.out.println("This Vehicle is car");
}

}
public class Test {
public static void main(String[] args){
Vehicle v1=new Vehicle();
Car c1=new Car();
v1.Vehicle();
c1.Car();
}

}