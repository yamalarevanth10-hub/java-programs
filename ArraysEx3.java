class ArraysEx3{
public static void main(String[] args){
createArray();
}
static void createArray(){
int arr[] = new int[6];
for(int i=0;i<arr.length;i++){
arr[i] = i+1;
System.out.println(arr[i]);
}

}

}