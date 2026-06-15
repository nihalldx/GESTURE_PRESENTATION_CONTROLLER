import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Scalar;
import org.opencv.highgui.HighGui;
import org.opencv.videoio.VideoCapture;
import org.opencv.imgproc.Imgproc;

public class Main {

    static {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
    }

    public static void main(String[] args) {

        VideoCapture camera = new VideoCapture(0, 700);

        if (!camera.isOpened()) {
            System.out.println("Error: Camera not detected!");
            return;
        }

        System.out.println("Camera Started Successfully!");

        Mat frame = new Mat();

        while (true) {

            camera.read(frame);
            Mat processingFrame = frame.clone();

            if (frame.empty()) {
                System.out.println("No frame captured!");
                break;
            }

            // Detect Gesture
            String gesture = GestureDetector.detectGesture(processingFrame);

            // Action Mapping
            String action = "";

            switch (gesture) {

                case "OPEN PALM":
                    action = "START PRESENTATION";
                    break;

                case "FIST":
                    action = "PAUSE";
                    break;

                case "2 FINGERS":
                    action = "NEXT SLIDE";
                    break;

                case "5 FINGERS":
                    action = "PREVIOUS SLIDE";
                    break;

                default:
                    action = "NO ACTION";
            }

            // Display Gesture
            Imgproc.putText(
                    frame,
                    "Gesture: " + gesture,
                    new Point(30, 50),
                    Imgproc.FONT_HERSHEY_SIMPLEX,
                    1,
                    new Scalar(0, 255, 0),
                    2
            );

            // Display Action
            Imgproc.putText(
                    frame,
                    "Action: " + action,
                    new Point(30, 100),
                    Imgproc.FONT_HERSHEY_SIMPLEX,
                    1,
                    new Scalar(255, 0, 0),
                    2
            );

            // Show Camera Feed
            HighGui.imshow("IntelliSlide Camera", frame);

            // ESC key to exit
            if (HighGui.waitKey(30) == 27) {
                break;
            }
        }

        camera.release();
        HighGui.destroyAllWindows();
    }
}