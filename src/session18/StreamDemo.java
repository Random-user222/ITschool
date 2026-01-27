package session18;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {

    public static void main(String[] args) {
//        demoFilterForEach();
//        System.out.println(demoMapCollect());
//        demoDistrictSortedAndCollect();
//        demoFlatMapAndCollect();
        demoCount();
    }


    private static void demoFilterForEach(){
        List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
        numbers.stream()
                .filter( n -> n % 3 == 0 )
                .forEach( n -> System.out.print(n + " "));
    }

    private static List<String> demoMapCollect(){
        List <Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
        List<String> numbersAsStrings = numbers.stream()
                .map(n -> "nr: " + n)
                .collect(Collectors.toList());

        return numbersAsStrings;
    }

    private static void demoDistrictSortedAndCollect(){
        List<Integer> numbers = List.of(1,2,3,4,5,34,4,3,4,3,2,1);
        List<Integer> newNumbers = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(newNumbers);
    }

    private static void demoFlatMapAndCollect(){
        List<List<String>> listOfList = List.of(List.of("a", "b"), List.of("c", "d"), List.of("e"));
        List<String> list = listOfList.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println(list);
    }

    private static void demoCount(){
        List<String> list = List.of("Marcel", "Marcel", "Ion");
        long count = list.stream()
                .filter(n -> n.length() > 3)
                .count();
        System.out.println(count);
    }
}
