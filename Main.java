import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        UList<String> list = new UList<>();

        list.add("A");
        list.add("B");
        list.add("C");

        System.out.println(list);       // [A, B, C]
        System.out.println("Tar bort denna: " + list.get(1)); // B

        list.remove("B");

        System.out.println(list);       // [A, C]

        for(String s : list) {
            System.out.println(s);
        }
    }
}