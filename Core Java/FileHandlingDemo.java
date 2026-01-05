// Concepts Covered:
// File I/O, FileWriter, BufferedReader

import java.io.*;

public class FileHandlingDemo {

    public static void main(String[] args) throws Exception {

        FileWriter fw = new FileWriter("data.txt");
        fw.write("ISS Assignment");
        fw.close();

        BufferedReader br =
                new BufferedReader(new FileReader("data.txt"));
        System.out.println(br.readLine());
        br.close();
    }
}
