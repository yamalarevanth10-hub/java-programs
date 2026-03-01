class Students1{
private int rollno;
private String name;
Students1(){
this.rollno=123;
this.name="Vandy";
}
Students1(int rollno,String name){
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
}
public class Studentname{
public static void main(String[] args){
Students1 s1=new Students1();
Students1 s2=new Students1(123,"Vandy");
System.out.println("object-direct access\n"+s1.rollno+" "+s1.name);
System.out.println("Using getter");
System.out.println(s2.getRollno()+" "+s2.getName());
s1.setRollno(124);
s1.setName("Revanth");
System.out.println("After setter");
System.out.println(s1.getRollno()+" "+s1.getName());

}

}
