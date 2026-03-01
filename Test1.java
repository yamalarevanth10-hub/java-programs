class Runnable{
public void run(){
System.out.println("Runnable class");
}

}
class Test1{
public static void main(String[] args){
Runnable r = new Runnable();
r.run();
System.out.println("Main class");
}

}