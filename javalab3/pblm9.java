import java.io.*;

class FileProcessor {

    void process() throws IOException {
        System.out.println("Processing File");
    }

    void process(String filename) throws IOException {
        System.out.println("Processing: " + filename);
    }

    void process(String filename, String mode) throws IOException {
        System.out.println("File: " + filename);
        System.out.println("Mode: " + mode);
    }
}

class TextProcessor extends FileProcessor {

    @Override
    void process() throws FileNotFoundException {
        System.out.println("Processing Text File");
    }
}

class ImageProcessor extends FileProcessor {

    @Override
    void process() {
        System.out.println("Processing Image File");
    }
}

public class pblm9 {
    public static void main(String[] args) {

        FileProcessor[] processors = {
            new TextProcessor(),
            new ImageProcessor()
        };

        for (FileProcessor p : processors) {
            try {
                p.process();
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        FileProcessor f = new FileProcessor();

        try {
            f.process("data.txt");
            f.process("image.jpg", "Read");
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}


