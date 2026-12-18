/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem2;

/**
 *
 * @author ubuntu
 */
public class Main {
    public static void main(String[] args) {
        FileTReader r1 = new FileTReader("file1.txt");
        FileTReader r2 = new FileTReader("file2.txt");
        FileTReader r3 = new FileTReader("file3.txt");

        r1.setName("Reader-1");
        r2.setName("Reader-2");
        r3.setName("Reader-3");

        r1.start();
        r2.start();
        r3.start();
    }
}
