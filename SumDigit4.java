class SumDigit4{
public static void main(String[] args){
int n= 102479;
SumDigit4 ds = new SumDigit4();
int res = ds.findSumDigit4(n);
System.out.println(res);
}

int findSumDigit4(int n ){
int sum = 0;
while(n>0){
sum = sum+(n%10);
n=n/10;
}

return sum;

}

}