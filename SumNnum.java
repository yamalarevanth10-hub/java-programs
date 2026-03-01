import java.util.Scanner;
class SumNnum {
public static void main(String[] args){
Scanner scan = new Scanner(System.in);
System.out.print("enter value of n: ");
int n = scan.nextInt();
int sum = 0;

for(int i=0;i<=n;i++){
sum = sum+i;
}

System.out.print(sum);

}

}