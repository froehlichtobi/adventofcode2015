import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class day1 {
    public static void main(String[] args) {
        String inputFile = "./src/input.in";
        try (
                Scanner scanner = new Scanner(new File(inputFile));
        ) {
            String input = scanner.next();
            int floor = 0;
            for (int i = 0; i < input.length(); i++) {
                if (input.charAt(i) == '(')
                    floor++;
                else
                    floor--;
                if (floor == -1)
                    System.out.println(i);
            }
            System.out.println(floor);
        } catch (FileNotFoundException e) {
            System.out.println("file not found");
        }
    }

}
