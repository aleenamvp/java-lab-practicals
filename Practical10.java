import java.io.*;

public class Practical10 {
    public static void main(String[] args) throws IOException {

        // Character stream (text file)
        FileWriter fw = new FileWriter("test.txt");
        fw.write("Hello File");
        fw.close();

        FileReader fr = new FileReader("test.txt");
        int ch;

        while ((ch = fr.read()) != -1)
            System.out.print((char) ch);

        fr.close();
        System.out.println();

        // Byte stream (binary file)
        FileOutputStream fos = new FileOutputStream("test.dat");
        fos.write(new byte[]{65, 66, 67});
        fos.close();

        FileInputStream fis = new FileInputStream("test.dat");
        int b;

        while ((b = fis.read()) != -1)
            System.out.print((char) b + " ");

        fis.close();
        System.out.println();

        // File class
        File f = new File("test.txt");
        System.out.println("Name: " + f.getName());
        System.out.println("Size: " + f.length() + " bytes");

        f.delete();
        new File("test.dat").delete();
    }
}
