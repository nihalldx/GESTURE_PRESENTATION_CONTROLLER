import java.io.IOException;

public class PythonRunner {

    public static void startPython() {

        try {

            ProcessBuilder pb =
                    new ProcessBuilder(
                            "python",
                            "src/gesture_ai.py"
                    );

            pb.inheritIO();

            pb.start();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}