//01- without returntype with parameter
class SumDigitII{
public static void main(String[] args){
int n = 102479;
SumDigitII ds = new  SumDigitII();
ds.findSumDigitII(n);

}

static void findSumDigitII(int n ){
int sum = 0;

while(n>0){
sum = sum+(n%10);
n=n/10;
}

System.out.println("sum of digit: "+sum);

}


}