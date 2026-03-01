import java.util.Scanner;
class Stringupc1{
public static void main(String[] args){
Stringupc1 obj = new Stringupc1();
obj.stringUpperc();

}
void stringUpperc(){
Scanner scan = new Scanner(System.in);
String str = scan.next();
String temp=" ";
for(int i=0;i<str.length();i++){
int asci = str.charAt(i);
if(asci>96&&asci<123){
int n = asci-32;
char ch = (char)n;
System.out.println(ch);
}
}

}

}


