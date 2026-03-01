public class Overloading {
    public int num1;
    public int num2;
    public int sum;

    public static void main(String[] args) {
        Overloading obj1 = new Overloading();
        Overloading obj2 = new Overloading();
        Overloading obj3 = new Overloading();

        obj1.addition();                    
        obj2.addition(10, 20);              
        obj3.addition(32.45f, 587.655f);    
    }

    public void addition() {
        num1 = 100;
        num2 = 50;
        sum = num1 + num2;
        System.out.println("Sum of integers: " + sum);
    }

    public void addition(int num1, int num2) {
        int sum = num1 + num2;
        System.out.println("Sum of integers: " + sum);
    }

    public void addition(float num1, float num2) {
        float sum = num1 + num2;
        System.out.println("Sum of floats: " + sum);
    }
}
