import java.util.Scanner;
class Sepdigitii{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("enter value of the n: ");
int n = scan.nextInt();
String s = String.valueOf(n);

System.out.println("output: ");

for (int i=0;i<s.length();i++){
System.out.println(s.charAt(i));
}

}

}