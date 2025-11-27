package session3;

import javax.swing.*;

public class Casting {
    public static void main(String[] args) {

        float floatValue = 1.0f;
        double doubleValue = 4.0d;
        byte byteValue = 7;
        short shortValue = 7;
        int intValue = 7;
        long longValue = 10;
        long longValue2 = 9585096854609L;

        short rez1 = byteValue;
        System.out.println(rez1);

        short rez2 = (short) longValue;
        System.out.println(rez2);

        short rez3 = (short) longValue2;
        System.out.println(rez3);

        int rez4 = (int) 1.0f;
        System.out.println(rez4);

        float rez5 = longValue - floatValue;
        System.out.println(rez5);

        intValue = Integer.MAX_VALUE;
        System.out.println(intValue);
        intValue = Integer.MIN_VALUE;
        System.out.println(intValue);

        System.out.println(10 % 3);
        System.out.println(16 % 5);
    }
}
