class Upper2Lower{
public static void main(String[] args){
Upper2Lower obj = new Upper2Lower();
obj.convert2Upper();
}
void convert2Upper(){
String str = "AMMA";
String temp = "";
int i = 0;
while(i<str.length()){
int asci = str.charAt(i);
if(asci>64&&asci<91){
int t = asci + 32;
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