class Employee{
private int emp_id;
private String emp_name;
private String emp_dateofjoin;
Employee(){
this.emp_id=134;
this.emp_name="Pavan";
this.emp_dateofjoin="12-12-2024";
}
Employee(int id,String name,String doj){
this.emp_id=id;
this.emp_name=name;
this.emp_dateofjoin=doj;
}
void setEmp_id(int id){
this.emp_id=id;
}
void setEmp_name(String name){
this.emp_name=name;
}
void setEmp_dateofjoin(String doj){
this.emp_dateofjoin=doj;
}
int getEmp_id(){
return this.emp_id;
}
String getEmp_name(){
return this.emp_name;
}
String getEmp_dateofjoin(){
return this.emp_dateofjoin;
}
}
public class Employeedetails{
public static void main(String[] args){
Employee e1=new Employee();
Employee e2=new Employee(134,"Pavan","12-12-2024");
System.out.println("Before updation: ");
System.out.println(e2.getEmp_id()+" "+e2.getEmp_name()+" "+e2.getEmp_dateofjoin());
e1.setEmp_id(123);
e1.setEmp_dateofjoin("01-01-2025");
System.out.println("After updation: ");
System.out.println(e1.getEmp_id()+" "+e1.getEmp_name()+" "+e1.getEmp_dateofjoin());
}
}
