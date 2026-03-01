class CharArr{
public static void main(String[] args){

char[] ch = new char[]{'A','B','Z'};
char x = 'a';
int flag=0;
for(int i=0;i<ch.length;i++){
if(ch[i]==x){
System.out.println(x+"found");
flag=1;
break;
}
}
if(flag==0){
System.out.println("not found");
}

}

}

