import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class main {
    public static void main(String[]args){
        List<personagem> ls = new ArrayList<>();
        ls.add(new personagem("will", 32));
        ls.add(new personagem("carolos", 34));
        ls.stream()
                .map(a -> a.getNome().toUpperCase())
                .forEach(System.out::println);
    }
}
