class NumInt{
public static void main(String[] args){
NumInt obj = new NumInt();
obj.charNum();
}
void charNum(){
String str = "re143vandy";
int count = 0;
for(int i = 0;i<str.length();i++){
char ch  = str.charAt(i);
if(ch>='0' && ch<='9'){
count++;
}
}
System.out.println("Number of Int: "+count);
}
}