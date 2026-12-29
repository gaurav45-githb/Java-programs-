import java.io.File;

class DeleteFile {
    public static void main(String args[]) {
        File f = new File(args[0]);

        File files[] = f.listFiles();

        for (File x : files) {
            if (x.getName().endsWith(".txt")) {
                x.delete();
                System.out.println("File deleted: " + x.getName());
            }
        }
    }
}