package session7;
import javax.swing.*;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Random;

public class UtilsExample {
    public static void main(String[] args) {
//        localDateExamples();
//        localDateTime();
//        randomExample();
//        mathExample();
        durationExample();
    }

    public static void localDateExamples (){
        LocalDate today = LocalDate.now();
        System.out.println(today);

        LocalDate tenDays = today.plusDays(10);
        System.out.println(tenDays);

        System.out.println("2 months from now: " + today.plusMonths(2));
        System.out.println("4 years from now: " + today.plusYears(4));

        LocalDate todayFormat = LocalDate.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formatedDate = todayFormat.format(format);
        System.out.println(formatedDate);
    }

    public static void localDateTime (){
        LocalDateTime today = LocalDateTime.now();
        System.out.println(today);

        LocalDateTime future = LocalDateTime.of(2025,12,9,20,05);
        String result = future.isBefore(today)? "Before" : "After";
        System.out.println(result);
        System.out.println(future);

        java.util.Date utilDate = new java.util.Date();
        java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
        System.out.println("util date: " + utilDate);
        System.out.println("sql date: " + sqlDate);

        Timestamp timestamp = new Timestamp(sqlDate.getTime());
        System.out.println(timestamp);

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        String formatted = simpleDateFormat.format(utilDate);
        System.out.println(formatted);
    }

    public static void randomExample(){
        Random random = new Random();
        int number = random.nextInt(100);
        System.out.println(number);

        double randomDouble = random.nextDouble();
        System.out.println(randomDouble);

        String [] name = {"Marcela", "Marcel", "Ion"};
        System.out.println(name[random.nextInt(name.length)]);

        System.out.println(random.nextBoolean());
    }

    public static void mathExample(){
        int number1 = 1;
        int nr2 = 332;
        System.out.println(Math.min(number1,nr2));
        System.out.println(Math.max(number1,nr2));
    }

    public static void durationExample(){
        LocalDateTime time1 = LocalDateTime.now();
        LocalDateTime time2 = time1.plusDays(1).minusHours(5).plusMinutes(21);
        Duration duration = Duration.between(time1, time2);
        System.out.println(duration);
    }
}
