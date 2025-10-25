import java.util.*;
import java.util.stream.*;

public class StringFilter {
  public static void main(String[] args) {
    List<String> words = Arrays.asList("java", "lambda", "code", "expression", "api");

    List<String> result = words.stream()
        .filter(s -> s.length() >= 5)
        .map(String::toUpperCase)
        .toList();

    System.out.println(result);
  }
}
