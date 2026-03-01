import java.util.Scanner;
class SumNdigit{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("enter value of n: ");
int n = scan.nextInt();
int sum=0;

System.out.println("output: ");

while(n>0){
sum=sum+(n%10);
n=n/10;
}
System.out.println("Sum of digits: "+sum);


}

}