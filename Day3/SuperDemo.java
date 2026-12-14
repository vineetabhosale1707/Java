class Parent {
    String name;

    Parent(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Parent Name: " + name);
    }
}

class Child extends Parent {
    String childName;

    Child(String name, String childName) {
        super(name);
        this.childName = childName;
    }

    void display() {
        super.display();
        System.out.println("Child Name: " + childName);
    }
}

public class SuperDemo {
    public static void main(String[] args) {

        Child c = new Child("Raj", "Rahul");

        c.display();
    }
}