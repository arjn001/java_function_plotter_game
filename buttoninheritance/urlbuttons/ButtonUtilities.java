package buttoninheritance.urlbuttons;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class ButtonUtilities {
    private void openBrowser(String url) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (IOException | URISyntaxException ex) {
                ex.printStackTrace(System.out);
            }
        } else {
            System.out.println("Desktop is not supported on this platform.");
        }
    }
}
