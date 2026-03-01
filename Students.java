public class Students{
private int rollno;
private String name;
Students(){
this.rollno=123;
this.name="Revanth";
}
Students(int rollno,String name){
this.rollno=rollno;
this.name=name;
}
void setRollno(int rollno){
this.rollno=rollno;
}
void setName(String name){
this.name=name;
}
int getRollno(){
return this.rollno;
}
String getName(){
return this.name;
}
public static void main(String[] args){
Students s1=new Students();
Students s2=new Students(123,"Revanth");
System.out.println("object-direct access\n"+s1.rollno+" "+s1.name);
System.out.println("Using getter");
System.out.println(s2.getRollno()+" "+s2.getName());
s1.setRollno(124);
s1.setName("Amma");
System.out.println("After setter");
System.out.println(s1.getRollno()+" "+s1.getName());
}

}