class Vehicle3{
protected String brand="Mahindra";
protected int model=2022;
protected String type="SUV";
public void honk(){
System.out.println("honk honk");
}
}
public class Car3 extends Vehicle3{
void display(){
System.out.println(this.brand+" "+this.model+" "+this.type);
}
public static void main(String[] args){
Car3 obj=new Car3();
obj.display();
obj.honk();
}
}