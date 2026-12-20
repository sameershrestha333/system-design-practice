package lld.problems.filesystem.demo;

import lld.problems.filesystem.FileSystem;

public class FileSystemDemo {
    public static void main(String[] args) {
        FileSystem fs = new FileSystem();
        fs.mkdir("/Documents");
        fs.mkdir("/Documents/Projects");
        fs.createFile("/Documents/Resume.txt");
        fs.createFile("/Documents/Projects/Java.txt");

        fs.write("/Documents/Resume.txt", "Hello");
        fs.write("/Documents/Projects/Java.txt", "Java");

        System.out.println("Resume: " + fs.read("/Documents/Resume.txt"));
        System.out.println("Documents: " + fs.ls("/Documents"));
        System.out.println("Total size: " + fs.getSize("/Documents"));

        fs.delete("/Documents", true);
        System.out.println("After deletion: " + fs.ls("/"));
    }
}
