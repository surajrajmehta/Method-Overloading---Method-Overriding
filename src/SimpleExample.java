class MathOperations {

    // Method Overloading
    void add(int a, int b) {
        System.out.println("Sum of two numbers: " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Sum of three numbers: " + (a + b + c));
    }
}

class Parent {

    void show() {
        System.out.println("This is Parent class");
    }
}

class Child extends Parent {

    // Method Overriding
    @Override
    void show() {
        System.out.println("This is Child class");
    }
}

public class SimpleExample {

    public static void main(String[] args) {

        System.out.println("=== Method Overloading ===");
        MathOperations obj = new MathOperations();
        obj.add(5, 10);
        obj.add(5, 10, 15);

        System.out.println("\n=== Method Overriding ===");
        Parent p = new Parent();
        Parent c = new Child();

        p.show();
        c.show();
    }
}