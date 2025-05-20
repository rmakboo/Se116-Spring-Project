import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FileOperations {
    private boolean logActive;
    private Writer logWriter;

    public void log(String filename) {

        try {
            this.logWriter = new FileWriter(filename);
            System.out.println("Logging started to " + filename);
            logActive = true;
        } catch (IOException e) {
            System.out.println("LOGGING was not enabled");
            e.printStackTrace();
        }

    }

    public void logStop() throws IOException {
        if (logActive == true) {
            System.out.println("LOGGING was DISABLED");
            logActive = false;
            logWriter.close();
        } else {
            System.out.println("LOGGING was already DISABLED");
        }
    }

    public void writeToLog(String text) {
        if (logActive && logWriter != null) {
            try {
                logWriter.write(text + System.lineSeparator());
                logWriter.flush();
            } catch (IOException e) {
                System.out.println("ERROR: Failed to write to log file");
            }
        }
    }

    public boolean isLogActive() {
        return logActive;
    }

    public List<String> readFromTextFile(String filename) {
        List<String> commands = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filename), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                // Satır sonu karakterlerini temizle
                line = line.replaceAll("\r", "").trim();
                if (!line.isEmpty()) {
                    commands.add(line);
                }
            }

        } catch (IOException e) {
            System.out.println("ERROR: Could not read from file: " + filename);
        }
        return commands;
    }


    public BaseFiniteStateMachine readFromBinaryFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (BaseFiniteStateMachine) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("ERROR: Could not load FSM from binary file: " + filename);
            return null;
        }
    }
}

