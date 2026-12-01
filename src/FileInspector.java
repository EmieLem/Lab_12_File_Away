import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser("src");
        int choice = chooser.showOpenDialog(null);
        if (choice != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        int lines = 0;
        int words = 0;
        int characters = 0;

        try {
            Scanner input = new Scanner(file);
            while (input.hasNextLine()) {
                String line = input.nextLine();
                System.out.println(line);
                lines = lines + 1;
                characters = characters + line.length();

                String trimmedLine = line.trim();
                if (!trimmedLine.isEmpty()) {
                    String[] lineWords = trimmedLine.split("\\s+");
                    words = words + lineWords.length;
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not open " + file.getName());
            return;
        }

        System.out.println();
        System.out.println("File: " + file.getName());
        System.out.println("Lines: " + lines);
        System.out.println("Words: " + words);
        System.out.println("Characters: " + characters);
    }
}