package session5;
import java.util.Scanner;

public class SwitchStatement {
    static Scanner input = new Scanner(System.in);

    public static final int MONDAY = 1;
    public static final int TUESDAY = 2;
    public static final int WEDNESDAY = 3;
    public static final int THURSDAY = 4;
    public static final int FRIDAY = 5;

    public static void main(String[] args) {
//        printDayOfWeek();
        printDayOfWeekSimpleVersion();
    }

    private static void printDayOfWeek(){
        System.out.print("Enter the day: ");
        String day = input.nextLine();

        switch (day){
            case "Monday":
                System.out.println("Today is Monday");
                break;
            case "Tuesday":
                System.out.println("Today is Tuesday");
                break;
            case "Wednesday":
                System.out.println("Today is Wednesday");
                break;
            case "Thursday":
                System.out.println("Today is Thursday");
                break;
            case "Friday":
                break;
            default:
                System.out.println("Is Weekend");
        }
    }

    private static void printDayOfWeekSimpleVersion(){
        System.out.print("Choose a number: ");
        int day = input.nextInt();

        switch (day){
            case MONDAY -> System.out.println("Today is Monday");
            case TUESDAY-> System.out.println("Today is Tuesday");
            case WEDNESDAY -> System.out.println("Today is Wednesday");
            case THURSDAY -> System.out.println("Today is Thursday");
            case FRIDAY -> System.out.println("Today is Friday");
            default -> System.out.println("Weekend");
        }
    }
}
