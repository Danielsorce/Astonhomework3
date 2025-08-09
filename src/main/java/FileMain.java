import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FileMain {

    private static final Logger logger = Logger.getLogger(FileMain.class.getName());

    public static void writeToFile(String data) throws FileProcessingException {
        try (FileOutputStream fos = new FileOutputStream("D:\\doc.txt")) {
            fos.write(data.getBytes());
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Ошибка при записи в файл", e);
            throw new FileProcessingException("Ошибка при записи в файл", e);
        }
    }

    public static String readFromFile() throws FileProcessingException {
        try (FileInputStream fis = new FileInputStream("D:\\doc.txt")) {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] temp = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(temp)) != -1) {
                buffer.write(temp, 0, bytesRead);
            }
            return buffer.toString();
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Ошибка при чтении файла", e);
            throw new FileProcessingException("Ошибка при чтении файла", e);
        }
    }

    public static void main(String[] args) {
        String data = "Hello World!";

        try {
            writeToFile(data);
            System.out.println("Данные успешно записаны в файл.");

            String content = readFromFile();
            System.out.println("Содержимое файла:\n" + content);

        } catch (FileProcessingException e) {

            logger.log(Level.SEVERE, "Произошла ошибка обработки файла", e);
            System.err.println("Произошла ошибка: " + e.getMessage());
        }
    }
}