import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class TryJava {
    public static void main(String[] args) {
//        System.out.println("Hello World");
//        List<Integer> numbers = List.of(1, 2, 3,4,5,6);
        List<String> strings = Arrays.asList("Kashif", "Ali", "Zara");

//        Consumer<List<String>> greeter = list -> {
//          for (String name : list){
//                System.out.println("Hello "+name);
//            }
//        };

        strings.forEach(name -> System.out.println("Hello "+name));

        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5,6,7,8);

//        integers.forEach(n -> {if (n%2==0) System.out.println(n);});

        integers.stream().filter( n -> n % 2 == 0).forEach(System.out::println);

        List<String> names = Arrays.asList("Kashif", "Asad", "Tahir");

        Long c = names.stream().filter(name -> name.startsWith("K")).count();
        System.out.println(c);

        integers.stream().forEach( n-> System.out.println(n*n));

        integers.stream().filter( n -> n%2== 1).forEach( n -> System.out.println(n*n*n));
    }
}
