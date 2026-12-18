/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 *
 * @author ubuntu
 */
public class FileTWrite extends Thread {
    private final String fileName;
    private final int count;

    public FileTWrite(String fileName, int count) {
        this.fileName = fileName;
        this.count = count;
    }

    @Override
    public void run() {
        Random rand = new Random();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            System.out.println("[" + getName() + "] Bắt đầu ghi file: " + fileName);
            for (int i = 0; i < count; i++) {
                int num = rand.nextInt(100); // Số ngẫu nhiên từ 0 đến 99
                bw.write(num + " ");
                Thread.sleep(50); // Tạm dừng ngắn để dễ quan sát các luồng chạy xen kẽ
            }
            bw.flush();
            System.out.println("[" + getName() + "] Đã ghi xong file: " + fileName);
        } catch (IOException | InterruptedException e) {
            System.err.println("[" + getName() + "] Lỗi khi ghi file " + fileName + ": " + e.getMessage());
        }
    }
}
