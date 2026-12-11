import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main
{
    public static void main(String[] args)
    {
        if (args.length != 1)
        {
            System.out.println("Usage: java Main <arguments>");
            return;
        }

        System.out.println("Argument: " + args[0]);

        List<String> text;

        try
        {
            text = Files.readAllLines(Path.of(args[0]));

            for (String line : text)
            {
                System.out.println(line);
            }
        }
        catch (Exception e)
        {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}