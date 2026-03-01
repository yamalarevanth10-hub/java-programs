public class Student5 {
    public int Vtuno;
    public String name;
    public String dept;
    public Student5() {
        this.Vtuno = 1;
        this.name = "Mohan";
        this.dept = "Mech";
    }

    public Student5(int Vtuno, String name, String dept) {
        this.Vtuno = Vtuno;
        this.name = name;
        this.dept = dept;
    }
    public void display() {
        System.out.println(this.Vtuno + " " + this.name + " " + this.dept);
    }
    public static void main(String[] args) {
        Student5 obj1 = new Student5(2, "Revanth", "CSE");
        Student5 obj2 = new Student5();
        obj1.display();
        obj2.display();
    }
}
