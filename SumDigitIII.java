class SumDigitIII{
public static void main(String[] args){
SumDigitIII ds=new SumDigitIII();
int res=ds.findSumDigitIII();
System.out.println(res);

}

int findSumDigitIII(){
int n = 102479;
int sum = 0;
while(n>0){
sum = sum+(n%10);
n=n/10;
}

return sum;

}

}