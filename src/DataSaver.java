import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<String>();

        String another;
        do {
            String firstName = SafeInput.getNonZeroLenString(input, "First name");
            String lastName = SafeInput.getNonZeroLenString(input, "Last name");

            String id = SafeInput.getNonZeroLenString(input, "ID (6 digits)");
            while (!id.matches("[0-9]{6}")) {
                id = SafeInput.getNonZeroLenString(input, "Enter exactly 6 digits for the ID");
            }

            String email = SafeInput.getNonZeroLenString(input, "Email");
            String yearText = SafeInput.getNonZeroLenString(input, "Birth year (4 digits)");
            while (!yearText.matches("[1-9][0-9]{3}")) {
                yearText = SafeInput.getNonZeroLenString(input, "Enter a four-digit birth year");
            }
            int birthYear = Integer.parseInt(yearText);

            String record = firstName + "," + lastName + "," + id + "," + email + "," + birthYear;
            records.add(record);

            another = SafeInput.getNonZeroLenString(input, "Add another record? (Y/N)");
            while (!another.equalsIgnoreCase("Y") && !another.equalsIgnoreCase("N")) {
                another = SafeInput.getNonZeroLenString(input, "Please enter Y or N");
            }
        } while (another.equalsIgnoreCase("Y"));

        String fileName = SafeInput.getNonZeroLenString(input, "CSV file name (without extension)");
        while (!fileName.matches("[a-zA-Z0-9 _-]+")) {
            fileName = SafeInput.getNonZeroLenString(input, "Use letters, numbers, spaces, underscores, or dashes");
        }
        File csvFile = new File("src", fileName.trim() + ".csv");

        try {
            if (csvFile.createNewFile()) {
                PrintWriter writer = new PrintWriter(csvFile);
                for (int i = 0; i < records.size(); i++) {
                    writer.println(records.get(i));
                }
                writer.close();
                if (writer.checkError()) {
                    System.out.println("There was a problem writing the records.");
                } else {
                    System.out.println("Saved " + records.size() + " records to " + csvFile.getPath());
                }
            } else {
                System.out.println("That file already exists. It was not changed.");
            }
        } catch (IOException e) {
            System.out.println("Could not save the file: " + e.getMessage());
        }
    }
}