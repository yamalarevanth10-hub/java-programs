import java.util.Scanner;
class NumComparision{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("enter the value of num1: ");
int num1 = scan.nextInt();
System.out.println("enter the value of num2: ");
int num2 = scan.nextInt();
System.out.println("enter the value of num3: ");
int num3 = scan.nextInt();

if(num1>num2){
System.out.print(num1+"is greater"); 
}
else if(num2>num3){
System.out.println(num2+"is greater");
}
else{
System.out.println(num3+"is greater");
}



}

}