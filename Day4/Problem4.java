class Parent {
    Parent() {
        System.out.println("Parent Constructor");
    }

    void display() {
        System.out.println("This is Parent class");
    }
}

class Child extends Parent {
    Child() {
        super();
        System.out.println("Child Constructor");
    }

    void show() {
        super.display();
        System.out.println("This is Child class");
    }
}

public class Problem4 {
    public static void main(String[] args) {
        Child c1 = new Child();
        c1.show();
    }
}