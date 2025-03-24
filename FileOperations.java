import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class FileOperations {
    private boolean logActive;
    private Writer logWriter;
    public void log(String filename)
    {

        try {
             this.logWriter = new FileWriter(filename);
            System.out.println("Logging started to "+filename);
            logActive=true;
        } catch (IOException e) {
            System.out.println("LOGGING was not enabled");
            e.printStackTrace();
        }

    }
    public void logStop() throws IOException {
        if (logActive==true) {
            System.out.println("LOGGING was DISABLED");
            logActive = false;
            logWriter.close();
        }
        else
        {
            System.out.println("LOGGING was already DISABLED");
        }
    }
    public void writeToLog(String text)
    {

    }



    //Load operation
}
