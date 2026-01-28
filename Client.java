class Parent2 {

    void show() {
        System.out.println("Parent class method");
    }
}

class Child2 extends Parent2 {
    void show() {
        System.out.println("child show class method");
    }

    void f1() {
        System.out.println("Child class method");
    }

}

public class Client {
    public static void main(String args[]) {

        Child2 obj = new Child2();
        obj.show();
    }
}