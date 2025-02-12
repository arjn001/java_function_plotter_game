package buttoninheritance;

import javax.swing.JOptionPane;

public class ErrorHandler {

    public static void showError(String message, String title) {
        JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE);
    }
    
}
