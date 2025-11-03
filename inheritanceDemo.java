
class Parent {

    void run() {
        System.out.println("running...");
    }
}

class child extends Parent {

    void walk() {
        System.out.println("walking....");
    }
}

class child2 extends child {

    void walk1() {
        System.out.println("walking1....");
    }
}

public class inheritanceDemo {

    public static void main(String[] args) {
        child2 c2 = new child2();
        c2.run();
        c2.walk();
        c2.walk1();
    }

}
