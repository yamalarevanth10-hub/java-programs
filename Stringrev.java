import java.util.Scanner;
class Stringrev{
public static void main(String[] args){
stringReverse();
}
static void stringReverse(){
Scanner scan = new Scanner(System.in);
String str = scan.next();
int i=str.length()-1;
while(i>=0){
System.out.println(str.charAt(i));
i--;
}

}

}

