class Arraysrch1{
public static void main(String[] args){
createArray();

}

static void createArray(){
int arr[] = new int[]{23,43,45,545};
int val = 43;
for(int i=0;i<arr.length;i++){
if(arr[i]==val){
System.out.println("value found");
break;
}
System.out.println(i);
}

}

}


