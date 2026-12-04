import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class Main {
  // it is an old method as compared to others.
  public static void main(String[] args) {
    File f = new File("filereading.txt");
    BufferedReader bf = null;

    try {
      FileReader fr = new FileReader(f);
      bf = new BufferedReader(fr);

      String str = bf.readLine();

      while (f != null) {
        System.out.print(f);
        str = bf.readLine();
      }

    } catch (Exception e) {
      System.out.println(e.getMessage());
    }

  }

}