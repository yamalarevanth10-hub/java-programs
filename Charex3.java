import java.util.Scanner;
class Charex3{
public static void main(String[] args){
Charex3 ch = new Charex3();
ch.charArray();
}
void charArray(){
Scanner scan = new Scanner(System.in);
char c = 'Z';
int asci = (int)c;
System.out.println("char to ascii conversion: "+asci);
ascitochar();
}
static void ascitochar(){
int num = 90;
char c = (char)num;
System.out.println("asci to char conversion: "+c);
}

}