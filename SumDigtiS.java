//00 - without returntype without parameter
class SumDigitS{
public static void main(String[] args){
findSumDigitS(n);
}

static void findSumDigitS(){
int n = 742;
int sum = 0;

while(n>0){
sum = sum+(n%10);
n=n/10;
}

System.out.println("sum of digit: "+sum);

}


}