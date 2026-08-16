//Read a text file line by line and write only lines containing ERROR to errors.txt.
//INFO Application started
//INFO User logged in
//ERROR Database connection failed
//INFO Retrying
//WARNING Slow response
//ERROR Timeout occurred
//
//Expected output:
//ERROR Database connection failed
//ERROR Timeout occurred
//
//Requirements:
//
//Use BufferedReader to read line by line.
//
//Use BufferedWriter for output.
//
//Do not load the entire file into memory.
//
//Use try-with-resources.
//
//Handle IOException.


package com.example.myapplication.Day4Assignment.sectionA;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.Buffer;

public class ErrorExtractor {

    public static void main(String[] args)
    {
        try(BufferedReader br=new BufferedReader(new FileReader(("C:\\Users\\vagrahari\\AndroidStudioProjects\\MyApplication2\\app\\src\\" +
                "main\\java\\com\\example\\myapplication\\Day4Assignment\\sectionA\\error.txt")));
            BufferedWriter bw=new BufferedWriter((new FileWriter("errorfind.txt")));)
        {
            String line;
            while((line=br.readLine())!=null)
            {
                if(line.contains("ERROR"))
                {
                    bw.write(line);
                    bw.newLine();

                }


            }

        }
        catch (IOException e)
        {
            e.printStackTrace();

        }



    }
}
