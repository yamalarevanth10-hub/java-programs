class Vehicle2{
protected String type ="SUV";
public void honk(){
System.out.println("Honk Honk");
}

}
public class Car2 extends Vehicle2{
public static void main(String[] args){
Car2 c1 = new Car2();
c1.honk();
System.out.println(c1.type);
}

}