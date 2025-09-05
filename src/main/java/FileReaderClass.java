import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileReaderClass {
    public static String fileReader(String fileName){
        StringBuilder content = new StringBuilder();
            try(InputStream is = FileReaderClass.class.getClassLoader().getResourceAsStream(fileName)) {
                if (is == null) return "Error: File not found";
                try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        content.append(line).append(" ");
                    }
                }
            }
        catch (FileNotFoundException e){
            return "Error: File not found";
        }
        catch(IOException e){
            return "Error: failed to read file";

        }
        return content.toString();
    }

}
