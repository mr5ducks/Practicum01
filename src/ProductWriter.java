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

public class ProductWriter
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<>();

        String id;
        String name;
        String description;
        double cost;
        String record;

        boolean done = false;

        System.out.println("Product Data Entry");

        do
        {
            id = SafeInput.getNonZeroLenString(in, "Enter Product ID");
            name = SafeInput.getNonZeroLenString(in, "Enter Product Name");
            description = SafeInput.getNonZeroLenString(in, "Enter Product Description");
            cost = SafeInput.getDouble(in, "Enter Product Cost");

            record = id + ", " + name + ", " + description + ", " + cost;
            records.add(record);

            done = SafeInput.getYNConfirm(in, "Are you done entering products");

        } while (!done);

        String fileName = SafeInput.getNonZeroLenString(
                in, "Enter file name like ProductTestData.txt");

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