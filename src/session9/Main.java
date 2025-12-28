package session9;

public class Main {
    public static void main(String[] args) {

        Person p1 = new Person("Marcel", 30);
        Person p2 = new Person("Ionut", 21);

        System.out.println(p1.getName());
        System.out.println(p2.getName());

        p1.setName("Andrei");
        System.out.println(p1.getName());

        p1.getDetails();
        p2.getDetails();

    }
}
