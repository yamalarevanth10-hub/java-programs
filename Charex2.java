import java.util.Scanner;
class Charex2{
public static void main(String[] args){
Charex2 ch = new Charex2();
ch.charArray();

}

void charArray(){
Scanner scan = new Scanner(System.in);
char c = scan.next().charAt(0);
System.out.println(c);
}

}