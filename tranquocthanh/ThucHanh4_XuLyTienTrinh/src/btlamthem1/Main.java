/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btlamthem1;

/**
 *
 * @author ubuntu
 */
public class Main {
    public static void main(String[] args) {
        FileTWrite t1 = new FileTWrite("file1.txt", 10);
        FileTWrite t2 = new FileTWrite("file2.txt", 10);
        FileTWrite t3 = new FileTWrite("file3.txt", 10);

        t1.setName("Writer-1");
        t2.setName("Writer-2");
        t3.setName("Writer-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
