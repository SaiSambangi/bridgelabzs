
package oops;

class Father {
    void property() {
        System.out.println("Father's property");
    }
}

class Son extends Father {
    void business() {
        System.out.println("Son's business");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Son s = new Son();

        s.property();
        s.business();
    }
}
