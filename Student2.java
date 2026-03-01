public class Student2{
public int Vtuno;
public String name;
public String dept;
public static void main(String[] args){
Student2 obj1 = new Student2();
obj1.initialise();
}
void initialise(){
Vtuno=2;
name="pavan";
dept="ECE";
System.out.println(Vtuno+" "+name+" "+dept);
}

}