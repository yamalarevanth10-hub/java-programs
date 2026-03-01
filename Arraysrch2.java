class Arraysrch2{
public static void main(String[] args){
createArray();

}

static void createArray(){
int arr[] = new int[]{23,43,45,545};
int val = 23;
for(int i=arr.length-1;i>=0;i--){
if(arr[i]==val){
System.out.println("value found");
break;
}
System.out.println(i);
}

}

}