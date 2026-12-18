/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem3;

/**
 *
 * @author ubuntu
 */
public class Main {
    public static void main(String[] args) {
        SharedFile sharedFile = new SharedFile("shared_data.txt");
        sharedFile.clearFile(); // Làm sạch file trước khi kiểm tra

        int soLanThucHien = 5;
        FileWriterThread writer = new FileWriterThread(sharedFile, soLanThucHien);
        FileReaderThread reader = new FileReaderThread(sharedFile, soLanThucHien);

        // Khởi chạy reader trước để kiểm chứng cơ chế wait() chờ writer ghi xong
        reader.start();
        writer.start();
    }
}
