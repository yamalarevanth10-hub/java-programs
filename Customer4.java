class Customer4{
private int customer_id;
private String name;
private int age;
private int wallet_balance;
Customer4(){
this.customer_id=1;
this.name="vandy";
this.age=20;
this.wallet_balance=700000;

}

Customer4(int id,String name,int age,int wallet_balance){
this.customer_id=id;
this.name=name;
this.age=age;
this.wallet_balance=wallet_balance;


}
void setCustomer_id(int id){
this.customer_id=id;
}
void setName(String name){
this.name=name;
}
void setAge(int age){
this.age=age;
}
void setWallet_balance(int walllet_balance){
this.wallet_balance=wallet_balance;
}
int getCustomer_id(){
return this.customer_id;
}
String getName(){
return this.name;
}
int getAge(){
return this.age;
}
int getWallet_balance(){
return this.wallet_balance;
}
}