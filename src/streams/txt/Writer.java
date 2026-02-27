package streams.txt;

import java.io.FileWriter;
import java.io.IOException;

public class Writer {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("text.txt");

            fw.write("Hello Character Stream");

            fw.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

