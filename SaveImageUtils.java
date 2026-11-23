import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class SaveImageUtils {
    public static void saveCroppedImage(BufferedImage croppedImage, JFrame parentFrame) {
        if (croppedImage == null) {
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Cutout");
        int userSelection = fileChooser.showSaveDialog(parentFrame);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try {
                ImageIO.write(croppedImage, "png", fileToSave);
                JOptionPane.showMessageDialog(parentFrame, "Image saved");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(parentFrame, "Could not save image: " + ex.getMessage());
            }
        }
    }
}