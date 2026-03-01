public class Studentd{
private int rollnum;
private String name;
private int contact;
private String DOB;
private String email;
Studentd(){
this.rollnum=51;
this.name="vandy";
this.contact=736671444;
this.DOB="27-06-2006";
this.email="vandy@gmail.com";
}
Studentd(int id,String name,int contact,String DOB,String email){
this.rollnum=id;
this.name=name;
this.contact=contact;
this.DOB=DOB;
this.email=email;
}
void setRollnum(int id){
this.rollnum=id;
}
void setName(String name){
this.name=name;
}
void setContact(int contact){
this.contact=contact;
}
void setDOB(String DOB){
this.DOB=DOB;
}
void setEmail(String email){
this.email=email;
}
int getRollnum(){
return this.rollnum;
}
String getName(){
return this.name;
}
int getContact(){
return this.contact;
}
String getDOB(){
return this.DOB;
}
String getEmail(){
return this.email;
}
public static void main(String[] args){
Studentd s1 = new Studentd();
Studentd s2 = new Studentd(51,"vandy",736671444,"27-06-2006","vandy@gmail.com");
System.out.println("Roll no: " +s1.rollnum+ "Name:" +s1.name+ "Contact: " +s1.contact+ "Date Of Birth: " +s1.DOB+ "Email: " +s1.email);
System.out.println(s2.getRollnum()+" "+s2.getName()+" "+s2.getContact()+" "+s2.getDOB()+" "+s2.getEmail());
}

}




