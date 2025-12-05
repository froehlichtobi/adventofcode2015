import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class day2 {
    public static void main(String[] args) {
        String inputFile = "./src/input.in";
        List<int[]> presents = new ArrayList<>();
        int paper = 0;
        try (
                Scanner scanner = new Scanner(new File(inputFile));
        ) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] dimensions = line.split("x");
                int[] present = new int[]{
                        Integer.parseInt(dimensions[0]),
                        Integer.parseInt(dimensions[1]),
                        Integer.parseInt(dimensions[2])
                };
                presents.add(present);
            }
            for (int i = 0; i < presents.size(); i++) {

                int side1 = presents.get(i)[0];
                int side2 = presents.get(i)[1];
                int side3 = presents.get(i)[2];
                int[] sides = new int[]{side1, side2, side3};
                Arrays.sort(sides);
                paper += side1 * side2 * side3;
                paper += sides[0]*2 + sides[1]*2;
            }
            System.out.println(paper);
        } catch (FileNotFoundException e) {
            System.out.println("file not found");
        }
    }
}
