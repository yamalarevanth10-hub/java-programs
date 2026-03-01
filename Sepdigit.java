import java.util.Scanner;
class Sepdigit{
public static void main(String[] args){
Scanner scan = new Scanner(System.in);

System.out.print("enter value of N: ");

int N = scan.nextInt();
int R;
System.out.println("output: ");

while(N!=0){
R = N%10;
System.out.println(R);
N = N/10;

}

}

}