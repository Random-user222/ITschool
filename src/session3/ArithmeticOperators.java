package session3;

public class ArithmeticOperators {
    public static void main(String[] args) {

        int varA = 21;
        int varB = 6;
        int varC = 3;
        int varD = 1;

        int rez1 = varA - varB / varC;
        System.out.println(rez1);
        System.out.println(varA - varB / varC);

        int rez2 = (varA - varB) / varC;
        System.out.println(rez2);

        int rez3 = varA / varC * varD + varB;
        System.out.println(rez3);

        int rez4 = varA / (varC * (varD + varB));
        System.out.println(rez4);

        int a = 2;
        int b = 3;
        int c = 4;

        System.out.println(a += b);
        System.out.println(a += 2);
        System.out.println(a += b + 13);
        System.out.println(a *= c * 2 + 2);

        a = 1;
        System.out.println(a++);
        System.out.println(a);
        System.out.println(++a);


    }
}
