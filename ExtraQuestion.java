// Stream functions:
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class ExtraQuestion {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10,12,65,30,15,10,15);

        //INBUILT FUNCTIONS IN STREAM:

        nums.stream().findFirst().ifPresent(System.out::println);
        System.out.println("COUNT OF ALL ELEMENTS: ");
        System.out.println(nums.stream().count()); //to count total elements of list

        System.out.println("All Even Numbers from LIST: ");
        nums.stream().filter(num->num%2==0).forEach(System.out::println);

        System.out.println("ALL NUMBERS STARTING WITH 1: ");
        nums.stream().filter(num->num.toString().startsWith("1")).forEach(System.out::println);

        //TO FIND DUPLICATE ELEMENT in given integers list: we will be using set
        System.out.println("CHECKING DUPLICATE ELEMENTS: ");
        Set<Integer> temp = new HashSet<>();
        nums.stream().filter(num->!temp.add(num)).forEach(System.out::println);

        //find max and min elements: return type is OPTIONAl(feature of JAVA 8)
        System.out.println("MAXIMUM VALUE IS: ");
        Optional<Integer> maximum = nums.stream().max(Integer::compareTo);
        System.out.println(maximum.orElse(null));


        System.out.println("MINIMUM VALUE IS: ");
        Optional<Integer> minimum = nums.stream().min(Integer::compareTo);
        System.out.println(minimum.orElse(null));

        //sort all values in ascending of given list using stream functions:
        System.out.println("SORTED LIST : ");
        nums.stream().sorted().forEach(System.out::println);

        //sort all values in descending order of given list:
        System.out.println("DESCENDING ORDER: ");
        nums.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        //to check duplicate in array
        int[] numbers = {1,2,4,6,4,5,1,2,9};
        if(Arrays.stream(numbers).distinct().count()!=numbers.length){
            System.out.println("Contains duplicate");
        }else{
            System.out.println("Does not contains duplicate");
        }

        //to use map to convert words to uppercase:
        List<String> words = Arrays.asList("Dev","Qa","test","ops");
        words.stream().map(word->word.toUpperCase()).forEach(System.out::println);

        //max element in array
        System.out.println("MAXIMUM ELEMENT IN ARRAY: ");
        Arrays.stream(numbers).max().ifPresent(System.out::println);

        //TO Concatenate two streams
        System.out.println("CONCATENATE TWO STREAMS");
        Stream<Integer> sy = Stream.of(1,2,3);
        Stream<Integer> sz = Stream.of(1,2,3);
        Stream.concat(sy,sz).forEach(System.out::println);

//        Random random = new Random();
//        Stream.generate(random::nextInt).limit(4).forEach(System.out::println);

        //Print date and time using JAVA 8 feature
        System.out.println("JAVA DATE TIME");
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime);

        //format in dd-MM-yyyy
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println(df.format(localDateTime));

        //Finding duplicate elements from arraylist with their count
        System.out.println("DUPLICATE ELEMENTS WITH THEIR COUNT:");
        List<String> values = Arrays.asList("Hey","there","Hey","hello","hi","how","hi");
        Map<String,Long> map = values.stream().collect(Collectors.groupingBy(s->s,Collectors.counting()));
        map.entrySet().stream().filter(m->m.getValue()>1).forEach(m-> System.out.println(m.getKey()+" : "+m.getValue()));


    }
}

