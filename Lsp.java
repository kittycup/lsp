class Bird {
    void eat() {
        System.out.println("Bird is eating");
    }
}

interface FlyingBird {
    void fly();
}

class Sparrow extends Bird implements FlyingBird {
    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

class Penguin extends Bird {
    void swim() {
        System.out.println("Penguin is swimming");
    }
}

public class LSPDemo {
    public static void main(String[] args) {
        Sparrow s = new Sparrow();
        s.eat();
        s.fly();

        Penguin p = new Penguin();
        p.eat();
        p.swim();
    }
}
