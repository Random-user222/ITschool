package session4;

public class JavaStatements {
    public static void main(String[] args) {

        int currentYear = 2025;
        int bDay = 2004;
        int diffYears = currentYear - bDay;

        if(diffYears < 18){
            System.out.println("Minor");
        }else {
            System.out.println("Major");
        }
    }
}
