import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class LaunchGame {
    public static void main(String[] args) {
        try {
            // Automatically look for index.html in the same folder where the program runs
            String currentDir = System.getProperty("user.dir");
            File htmlFile = new File(currentDir + File.separator + "index.html");

            if (!htmlFile.exists()) {
                System.out.println("ERROR: index.html not found!");
                System.out.println("Expected path: " + htmlFile.getAbsolutePath());
                System.out.println("Make sure index.html is in the same folder as LaunchGame.java");
                return;
            }

            if (!Desktop.isDesktopSupported()) {
                System.out.println("ERROR: Desktop is not supported. Open index.html manually.");
                return;
            }

            // Open default browser
            Desktop.getDesktop().browse(htmlFile.toURI());
            System.out.println("Launching game in your default browser...");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
