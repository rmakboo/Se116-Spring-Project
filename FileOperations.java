import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;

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

    //dosyalari binary sistemine cevirip geri yuklicak LOAD sistemi
    //dosya BaseFiniteStateMachine.load() kisminda kontrol edilcek (yapildi ama yine kontrol et)

    List<String> readFromTextFile(String filename)
    {

    }


    BaseFiniteStateMachine readFromBinaryFile(String filename)
    {

    }

}
