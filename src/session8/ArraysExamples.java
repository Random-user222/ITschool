package session8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class ArraysExamples {
    public static void main(String[] args) {
//        arrayExample1();
//        arrayExample2();
        arrayListExample();
    }

    public static void arrayExample1 (){
        String[] friends = {"Marcel", "Marcela", "Maria", "Marius"};
        System.out.println(friends[2]);
        System.out.println(friends.length);
        friends[2] = "Ionut";
        System.out.println(friends[2]);
        System.out.println(Arrays.toString(friends));
    }

    public static void arrayExample2 (){
        int [] numbers = {1, 2, 1, 2, 1, 2};
        System.out.println(Arrays.toString(numbers));
        System.out.println(numbers.length);
        Arrays.sort(numbers);
        System.out.println(numbers);
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.binarySearch(numbers, 2));
       int [] numbers2 = Arrays.copyOfRange(numbers, 2, 3);
        System.out.println(Arrays.toString(numbers2));
    }

    public static void arrayListExample (){
        List< String > friends = new ArrayList<>(Arrays.asList("Marcel", "Marcela", "Ronaldo"));
//        friends = List.of("Marcel", "Marcela", "Ronaldo");
        System.out.println(friends.get(2));
        System.out.println(friends.size());
        friends.add("Ionut");
        System.out.println(friends);
        friends.addFirst("Messi");
        System.out.println(friends);
    }

    public static void linkedList (){
        List<String> linked = new LinkedList<>();
        linked.add("Ionut");
    }
}
