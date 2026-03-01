class SumDigit4S{
public static void main(String[] args){
int n= 102479;
System.out.println(findSumDigit4S(n));
}

static int findSumDigit4S(int n ){
int sum = 0;
while(n>0){
sum = sum+(n%10);
n=n/10;
}

return sum;

}

}