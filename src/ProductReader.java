import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class ProductReader
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        JFileChooser chooser = new JFileChooser();
        File workingDirectory = new File(System.getProperty("user.dir") + "\\src");
        chooser.setCurrentDirectory(workingDirectory);

        int result = chooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION)
        {
            System.out.println("No file selected");
            return;
        }

        File selectedFile = chooser.getSelectedFile();
        Path file = selectedFile.toPath();

        // Column headers
        System.out.printf("%-10s %-15s %-30s %-8s%n",
                "ID#", "Name", "Description", "Cost");
        System.out.println("==============================================================");

        try
        {
            BufferedReader reader = Files.newBufferedReader(file);
            String line;

            while ((line = reader.readLine()) != null)
            {
                String[] fields = line.split(",");

                String id = fields[0].trim();
                String name = fields[1].trim();
                String description = fields[2].trim();
                String cost = fields[3].trim();

                System.out.printf("%-10s %-15s %-30s %-8s%n",
                        id, name, description, cost);
            }

            reader.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}