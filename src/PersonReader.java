import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class PersonReader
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


        System.out.printf("%-10s %-15s %-15s %-8s %-5s%n",
                "ID#", "Firstname", "Lastname", "Title", "YOB");
        System.out.println("======================================================");


        try
        {
            BufferedReader reader = Files.newBufferedReader(file);
            String line;

            while ((line = reader.readLine()) != null)
            {
                String[] fields = line.split(",");

                String id = fields[0].trim();
                String firstName = fields[1].trim();
                String lastName = fields[2].trim();
                String title = fields[3].trim();
                String yob = fields[4].trim();

                System.out.printf("%-10s %-15s %-15s %-8s %-5s%n",
                        id, firstName, lastName, title, yob);
            }

            reader.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}