
package buttoninheritance.urlbuttons;
//importing error handler

import buttoninheritance.ErrorHandler; // Import ErrorHandler

//imporint java.awt
import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import javax.swing.JOptionPane;

public class ButtonUtilities {

    //changing open browser to public static class
    public static void openBrowser(String url) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (IOException | URISyntaxException ex) {

                ErrorHandler.showError("Error opening URL: " + url + "\nPlease check the link.", "URL Error");
               
            }
        } else {
            ErrorHandler.showError("Desktop browsing is not supported on this platform.", "System Error");
        }
    }
}
