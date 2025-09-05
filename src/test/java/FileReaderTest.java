import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class FileReaderTest {
    @Test
    public void FileNotFoundTestRead(){
        String result = FileReaderClass.fileReader("not_existing.txt");
        assertEquals("Error: File not found", result);
    }
    @Test
    public void SuccessfulTestRead(){
        String result = FileReaderClass.fileReader("text.txt");
        System.out.println(result); // текстийг хэвлэх
        String normalized = result.replaceAll("[^a-zA-Z\\s]", "").toLowerCase();
        assertTrue(normalized.contains("paragraph"));

    }

}
