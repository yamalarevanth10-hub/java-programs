public class Student4{
public int Vtuno;
public String name;
public String dept;
public Student4(int Vtuno,String name,String dept){
this.Vtuno=Vtuno;
this.name=name;
this.dept=dept;
}
public static void main(String[] args){
Student4 obj1=new Student4(4,"Sri","Mech");
obj1.display();
}
public void display(){
System.out.println(this.Vtuno+" "+this.name+" "+this.dept);
}
}