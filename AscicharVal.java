import java.util.Scanner;
class AscicharVal{
public static void main(String[] args){
AscicharVal obj = new AscicharVal();
obj.asciVal();

}
void asciVal(){
Scanner scan = new Scanner(System.in);
String str = scan.next();
String temp=" ";
for(int i=0;i<str.length();i++){
int asci = str.charAt(i);
System.out.println(asci);
}

}


}