import java.util.Scanner;

class MulNnum {
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.println("enter value for the n: ");
int n = scan.nextInt();
int fact = 1;
System.out.print("output: ");
for(int i=1;i<=n;i++){
fact=fact*i;
}

System.out.print(fact);

}

}