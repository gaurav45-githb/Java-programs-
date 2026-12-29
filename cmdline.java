import java.io.*;
public class cmdline{
    public static void main(String[] args) throws Exception{
        String f = args[0];
        FileReader r = new FileReader(f);

        int c;
        while((c = r.read()) != -1){
            System.out.print((char) c);
        }
        System.out.println(args[0]);
        // System.out.println(args[1]);
    //     System.out.println(args[2]);
    }
}