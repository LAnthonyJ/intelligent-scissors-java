import java.awt.*;
import java.awt.geom.Area;
import java.awt.image.BufferedImage;
import java.util.List;

public class CroppingUtils {
    public static BufferedImage[] cropImage(BufferedImage originalImage, List<java.awt.Point> path) {
        if (path.isEmpty()) {
            return null;
        }

        // Build the selection polygon
        Polygon polygon = new Polygon();
        for (java.awt.Point p : path) {
            polygon.addPoint(p.x, p.y);
        }

        // Intersect the selection with the image bounds
        Area area = new Area(polygon);
        Rectangle imageBounds = new Rectangle(0, 0, originalImage.getWidth(), originalImage.getHeight());
        area.intersect(new Area(imageBounds));

        // Draw the selection overlay on the original image
        BufferedImage resultImage = new BufferedImage(originalImage.getWidth(), originalImage.getHeight(), originalImage.getType());
        Graphics2D g2dResult = resultImage.createGraphics();
        g2dResult.drawImage(originalImage, 0, 0, null);
        // Use red at 30% opacity
        Color semiTransparentRed = new Color(255, 0, 0, (int) (255 * 0.3));
        g2dResult.setColor(semiTransparentRed);
        g2dResult.fill(area);
        g2dResult.dispose();

        // Create a transparent image with the original dimensions BufferedImage
        BufferedImage croppedImageFullSize = new BufferedImage(originalImage.getWidth(), originalImage.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2dCroppedFullSize = croppedImageFullSize.createGraphics();
        g2dCroppedFullSize.setClip(area);
        g2dCroppedFullSize.drawImage(originalImage, 0, 0, null);
        g2dCroppedFullSize.dispose();

        return new BufferedImage[]{resultImage, croppedImageFullSize};
    }
}