class Animal {
void sound() {
System.out.println("Animal makes a sound");
}
}
class Dog extends Animal {
void sound() {
System.out.println("Dog barks");
}
}
class Cat extends Animal {
void sound() {
System.out.println("Cat meows");
}
}
public class Inheritanceex {
public static void main(String[] args) {
Animal a=new Animal();
Dog a1=new Dog();
Cat a2=new Cat();
a.sound();
a1.sound();
a2.sound();
}
}