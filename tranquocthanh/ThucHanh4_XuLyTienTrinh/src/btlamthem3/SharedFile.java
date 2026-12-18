/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author ubuntu
 */
public class SharedFile {
    private final String fileName;
    private boolean hasNewData = false; // Cờ đồng bộ: false = chờ ghi, true = chờ đọc

    public SharedFile(String fileName) {
        this.fileName = fileName;
    }

    // Phương thức đồng bộ hóa cho luồng GHI
    public synchronized void writeData(String data) {
        while (hasNewData) {
            try {
                wait(); // Chờ luồng đọc xử lý xong dữ liệu cũ
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(data);
            bw.newLine();
            bw.flush();
            System.out.println("[Writer] Đã ghi: " + data);
        } catch (IOException e) {
            System.err.println("[Writer] Lỗi ghi file: " + e.getMessage());
        }

        hasNewData = true;
        notifyAll(); // Đánh thức luồng đọc
    }

    // Phương thức đồng bộ hóa cho luồng ĐỌC
    public synchronized void readLastLine() {
        while (!hasNewData) {
            try {
                wait(); // Chờ luồng ghi đưa dữ liệu mới vào file
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        String lastLine = "";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }
            System.out.println("[Reader] Đã đọc: " + lastLine);
        } catch (IOException e) {
            System.err.println("[Reader] Lỗi đọc file: " + e.getMessage());
        }

        hasNewData = false;
        notifyAll(); // Đánh thức luồng ghi tiếp tục
    }

    // Xóa nội dung cũ trước khi chạy kiểm thử mới
    public void clearFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, false))) {
            bw.write("");
        } catch (IOException e) {
            System.err.println("Lỗi làm sạch file: " + e.getMessage());
        }
    }
}
