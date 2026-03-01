//00 - without returntype without parameter
class SumDigit{
public static void main(String[] args){
SumDigit ds = new SumDigit();
ds.findSumDigit();

}

void findSumDigit(){
int n = 742;
int sum = 0;

while(n>0){
sum = sum+(n%10);
n=n/10;
}

System.out.println("sum of digit: "+sum);

}


}