/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem3;

/**
 *
 * @author ubuntu
 */
public class FileReaderThread extends Thread {
    private final SharedFile sharedFile;
    private final int total;

    public FileReaderThread(SharedFile sharedFile, int total) {
        this.sharedFile = sharedFile;
        this.total = total;
    }

    @Override
    public void run() {
        for (int i = 1; i <= total; i++) {
            sharedFile.readLastLine();
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
