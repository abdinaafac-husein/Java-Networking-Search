import java.net.*;
import java.io.*;

public class NetworkSearch {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.google.com");
            URLConnection connection = url.openConnection();

            System.out.println("Connection successful!");
            System.out.println("Content Type: "
                    + connection.getContentType());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
