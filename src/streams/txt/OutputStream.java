package streams.txt;

import java.io.FileOutputStream;
import java.io.IOException;

public class OutputStream{
    public static void main(String[] args) {

        try {
            FileOutputStream fos = new FileOutputStream("sample.txt");

            String data = "Hello Java";

            fos.write(data.getBytes());

            fos.close();


        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

