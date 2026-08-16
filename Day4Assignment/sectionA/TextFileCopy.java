//Create a program that copies input.txt into output.txt.
//Use FileReader and FileWriter.
//Read until the end of the stream.
//Write the contents to the destination file.
//Handle IOException.
//Do not leave resources open.


package com.example.myapplication.Day4Assignment.sectionA;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class TextFileCopy {
   public static void main(String[] args)
   {
       try
           (FileReader fr=new FileReader
                   ("C:\\Users\\vagrahari\\AndroidStudioProjects\\MyApplication2\\" +
                           "app\\src\\main\\java\\com\\example\\myapplication\\Day4Assignment\\sectionA\\input.txt");
           FileWriter fw=new FileWriter("output.txt");)
       {
           int data;

           while((data=fr.read())!=-1)
           {
               System.out.print((char)data);
               fw.write((char)data);
           }

       }
       catch(IOException e)
       {
           e.printStackTrace();
       }

   }
}



