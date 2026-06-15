import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;

import java.util.ArrayList;
import java.util.List;

public class GestureDetector {

    public static String detectGesture(Mat frame) {

        // Create separate processing matrices
        Mat hsv = new Mat();
        Mat mask = new Mat();

        // Convert to HSV
        Imgproc.cvtColor(frame, hsv, Imgproc.COLOR_BGR2HSV);

        // Skin color range
        Scalar lowerSkin = new Scalar(0, 20, 70);
        Scalar upperSkin = new Scalar(20, 255, 255);

        // Detect skin
        Core.inRange(hsv, lowerSkin, upperSkin, mask);

        // Blur to reduce noise
        Imgproc.GaussianBlur(mask, mask, new Size(5, 5), 0);

        // Find contours
        List<MatOfPoint> contours = new ArrayList<>();

        Imgproc.findContours(
                mask,
                contours,
                new Mat(),
                Imgproc.RETR_EXTERNAL,
                Imgproc.CHAIN_APPROX_SIMPLE
        );

        // No hand found
        if (contours.isEmpty()) {
            return "NO HAND";
        }

        // Find largest contour
        double maxArea = 0;
        MatOfPoint largestContour = null;

        for (MatOfPoint contour : contours) {

            double area = Imgproc.contourArea(contour);

            if (area > maxArea) {
                maxArea = area;
                largestContour = contour;
            }
        }

        // Small contour ignore
        if (largestContour == null || maxArea < 3000) {
            return "NO HAND";
        }

        // Convex hull
        MatOfInt hull = new MatOfInt();
        Imgproc.convexHull(largestContour, hull);

        int hullPoints = hull.rows();

        // Gesture classification
        if (hullPoints > 40) {
            return "OPEN PALM";
        } else if (hullPoints > 25) {
            return "2 FINGERS";
        } else {
            return "FIST";
        }
    }
}