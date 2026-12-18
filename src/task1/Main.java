package task1;

public class Main {
    static void main() {
        Dog dog=new Dog("Dog");
        Cat cat=new Cat("Cat");
        Cow cow =new Cow("Cow");
        dog.makeSound();
        cat.makeSound();
        cow.makeSound();
        dog.sleep();
    }
}
