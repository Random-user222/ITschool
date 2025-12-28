package session6;

public class StringExample {
    public static void main(String[] args) {
//        stringPool();
//        stringOperators();
        stringMethods();
    }


    public static void stringPool(){
        String str1 = "Hello World";
        String str2 = "Hello World";
        String str3 = new String("Hello World");
        String str4 = new String("Hello World");

        System.out.println("str1 == str2 " +(str1 == str2));
        System.out.println("str1 location " + System.identityHashCode(str1));
        System.out.println("str2 location " + System.identityHashCode(str2));

        System.out.println("str3 == str4 " +(str3 == str4));
        System.out.println("str3 location " + System.identityHashCode(str3));
        System.out.println("str4 location " + System.identityHashCode(str4));
        System.out.println(str3.equals(str4));

        str2 = "hello world";
        System.out.println("str1 == str2 " +(str1 == str2));
        System.out.println("str1 location " + System.identityHashCode(str1));
        System.out.println("str2 location " + System.identityHashCode(str2));
    }

    public static void stringOperators(){
        String code1 = "PROD123";
        String code2 = new String("PROD123");
        String code3 = "PROD123";
        String code4 = "PROD";

        code4 = code4 + 123;
        System.out.println(code4);
        System.out.println(code1 == code4);
        System.out.println(code1 == code3);
    }

    public static void stringMethods(){
        String str1 = "Hello World";
        String str2 = "hello world";

        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));
        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1.length());
        System.out.println(str1.charAt(5));
        System.out.println(str1.indexOf('o'));
        System.out.println(str1.substring(1,6));
        System.out.println(str1.substring(1,1));

        System.out.println(str1.startsWith("H"));
        System.out.println(str1.startsWith("Hell"));
        System.out.println(str1.startsWith("Ha"));
        System.out.println(str1.endsWith("ld"));

        String str3 = "Hello World";
        System.out.println(str3.length() / 3);
    }
}
