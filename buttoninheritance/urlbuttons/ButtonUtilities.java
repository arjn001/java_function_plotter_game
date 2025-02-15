package buttoninheritance.urlbuttons;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import javax.swing.JOptionPane;

public class ButtonUtilities {
    public static void openBrowser(String url) { // Changed to public static
        System.out.println("Attempting to open URL: " + url); 
        
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI(url));
                System.out.println("URL opened successfully: " + url); 
            } catch (IOException | URISyntaxException ex) {
                System.out.println("Error opening URL: " + url); 
                JOptionPane.showMessageDialog(null, 
                    "Error opening URL: " + url + "\nPlease check the link.", 
                    "URL Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } else {
            System.out.println("Desktop browsing is not supported!"); 
            JOptionPane.showMessageDialog(null, 
                "Desktop browsing is not supported on this platform.", 
                "System Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
