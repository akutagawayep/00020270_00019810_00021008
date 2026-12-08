import java.util.NoSuchElementException;

public  class Main {
    public static void main(String[] args) {
        try {
            new KeyboardOrderApp().run();
        } catch (NoSuchElementException e) {
            // The input was closed (Ctrl+D / end of a file) while the app waited for a line.
            System.out.println();
            System.out.println("Input closed, hope to see you soon");
        }
    }
}