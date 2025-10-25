import java.util.*;

class Student {
  int id;
  String name;
  int marks;

  Student(int i, String n, int m) {
    id = i;
    name = n;
    marks = m;
  }
}

public class StudentMain {
  public static void main(String[] args) {
    List<Student> list = new ArrayList<>();

    list.add(new Student(1, "Alice", 85));
    list.add(new Student(2, "Bob", 91));
    list.add(new Student(3, "Charlie", 78));
    list.add(new Student(4, "David", 92));

    list.sort((a, b) -> b.marks - a.marks); // Sort descending

    System.out.println("Top 3 Students:");
    list.stream().limit(3)
        .forEach(s -> System.out.println(s.name + " (" + s.marks + ")"));
  }
}
