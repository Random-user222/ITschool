package session4;

import java.util.Objects;

public class Memory {
    public static void main(String[] args) {

        String hello1 = "Hello";
        String hello2 = "hello";
        String hello3 = new String("Hello");

        System.out.println(hello1 == hello2);
        System.out.println(hello1.equals(hello2));

        System.out.println(hello2 == hello3);
        System.out.println(hello2.equals(hello3));

        User user = new User("Marcel");
        User user2 = new User("Marcel");
        System.out.println(user == user2);
        System.out.println( user.equals(user2));
    }
}

class User{

    String firstName;

    public User(String name){
        this.firstName = name;
    }
}

