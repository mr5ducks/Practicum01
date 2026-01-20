import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<>();

        String id;
        String firstName;
        String lastName;
        String title;
        int yob;
        String record;

        boolean done = false;

        System.out.println("Person Data Entry");

        do
        {
            id = SafeInput.getNonZeroLenString(in, "Enter ID");
            firstName = SafeInput.getNonZeroLenString(in, "Enter First Name");
            lastName = SafeInput.getNonZeroLenString(in, "Enter Last Name");
            title = SafeInput.getNonZeroLenString(in, "Enter Title");
            yob = SafeInput.getRangedInt(in, "Enter Year of Birth", 1000, 2025);

            record = id + ", " + firstName + ", " + lastName + ", " + title + ", " + yob;
            records.add(record);

            done = SafeInput.getYNConfirm(in, "Are you done entering records");

        } while (!done);

        String fileName = SafeInput.getNonZeroLenString(in, "Enter file name like PersonTestData.txt");

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath(), "src", fileName);

        try
        {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (String rec : records)
            {
                writer.write(rec);
                writer.newLine();
            }

            writer.close();
            System.out.println("File written successfully.");

        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}