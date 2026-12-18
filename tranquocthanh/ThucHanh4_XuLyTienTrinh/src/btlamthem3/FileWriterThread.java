/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem3;

import java.util.Random;

/**
 *
 * @author ubuntu
 */
public class FileWriterThread extends Thread {
    private final SharedFile sharedFile;
    private final int total;

    public FileWriterThread(SharedFile sharedFile, int total) {
        this.sharedFile = sharedFile;
        this.total = total;
    }

    @Override
    public void run() {
        Random rand = new Random();
        for (int i = 1; i <= total; i++) {
            String data = "Lần " + i + " - Giá trị ngẫu nhiên: " + rand.nextInt(1000);
            sharedFile.writeData(data);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
