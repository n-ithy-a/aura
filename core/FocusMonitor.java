package core;
import java.io.*;

public class FocusMonitor extends Thread {
    @Override
    public void run() {
        try {
            while (true) {
                Process process = Runtime.getRuntime().exec("tasklist");
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.contains("chrome.exe") && line.contains("YouTube")) {
                        System.out.println("⚠️ Focus Alert: You're on YouTube again!");
                    }
                }
                Thread.sleep(15000); // check every 15 seconds
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
