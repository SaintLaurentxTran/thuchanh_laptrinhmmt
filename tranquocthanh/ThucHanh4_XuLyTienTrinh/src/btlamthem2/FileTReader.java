/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author ubuntu
 */
public class FileTReader extends Thread {
    private final String fileName;

    public FileTReader(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Bắt đầu đọc file: " + fileName);
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("[" + getName() + " - " + fileName + "] Nội dung: " + line);
                Thread.sleep(50);
            }
            System.out.println("[" + getName() + "] Đã đọc xong file: " + fileName);
        } catch (IOException | InterruptedException e) {
            System.err.println("[" + getName() + "] Lỗi khi đọc file " + fileName + ": " + e.getMessage());
        }
    }
}
