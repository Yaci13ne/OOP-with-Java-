import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class SumSquareDifference_test {
    private static String COMMAND = "java SumSquareDifference";

    public static void main(String[] args) {
        try {
            Process process = Runtime.getRuntime().exec(COMMAND);
            String line = null;
            BufferedReader in = new BufferedReader(new InputStreamReader(process.getInputStream()));
            while ((line = in.readLine()) != null) {
                System.out.println(COMMAND + " stdout:" + " " + line);
            }
            process.waitFor();
            System.out.println(COMMAND + ".exitValue() : " + process.exitValue());
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
