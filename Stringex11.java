class Stringex11{
public static void main(String[] args){
Stringex11 obj = new Stringex11();
obj.convert();
}
void convert(){
String str = "AaMa";
String temp = "";
int i = 0;
while(i<str.length()){
int asci = str.charAt(i);
if(asci>64&&asci<91){
int t = asci + 32;
char ch = (char)t;
temp = temp + ch;
}
else if(asci>96&&asci<123){
int t = asci -32;
char ch = (char)t;
temp = temp + ch;
}

else{
temp = temp + str.charAt(i);
}
i++;
}
System.out.print(temp);
}
}