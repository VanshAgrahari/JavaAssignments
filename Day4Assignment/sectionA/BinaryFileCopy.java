//Create a program to copy a binary file such as an image or PDF.
//        Use FileInputStream and FileOutputStream.
//        Read using a byte[] buffer instead of one byte at a time.
//        The copied file should remain usable/openable.
//        Marks: Text copy 10, binary copy 10.
//        package com.example.myapplication.Day4Assignment.sectionA;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BinaryFileCopy {
    public static void main(String[] args) {
        try (FileInputStream ip = new FileInputStream("C:\\Users\\vagrahari\\AndroidStudioProjects\\MyApplication2\\app\\src\\main\\java\\com\\example\\" +
                "myapplication\\Day4Assignment\\sectionA\\pngtree-nature-forest-sun-ecology-image_2256183.jpg");
             FileOutputStream op = new FileOutputStream("output.jpg");

        ) {
            byte[] buffer=new byte[10];
            int n;
            while((n=ip.read(buffer))!=-1)
            {
                op.write(buffer,0,n);
            }

        } catch (IOException e)
        {
            e.printStackTrace();
        }

    }
}
