import java.io.*;

public class WordCount {
  public static void main(String[] args) {
    try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
      String line;
      int words = 0, chars = 0, lines = 0;

      while ((line = br.readLine()) != null) {
        lines++;
        chars += line.length();
        words += line.split("\\s+").length;
      }

      System.out.println("Words: " + words);
      System.out.println("Characters: " + chars);
      System.out.println("Lines: " + lines);
    } catch (FileNotFoundException e) {
      System.out.println("File not found!");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
