package com.example.myapplication.Day4Assignment.sectionA;
//Build a command-line Log Analyzer.
//
//        INFO Application started
//        INFO User logged in
//        WARNING Disk usage is high
//        ERROR Database connection failed
//        INFO Retrying connection
//        ERROR Connection timeout
//        INFO User logged out
//        WARNING Memory usage is high
//        ERROR Service unavailable
//        INFO Application stopped
//
//        Your program must:
//
//        Accept a log file path as input, or use a configurable relative path.
//
//        Check whether the file exists.
//
//        Read the file safely.
//
//        Count INFO lines.
//
//        Count WARNING lines.
//
//        Count ERROR lines.
//
//        Print total log lines.
//
//        Print the first ERROR message.
//
//        Print a message when there are no ERROR entries.
//
//        Handle file access/I/O errors gracefully.
//
//        Expected output:
//
//        Total lines   : 10
//        INFO           : 5
//        WARNING        : 2
//        ERROR          : 3
//        First ERROR    : Database connection failed
//
//        Design requirement
//
//        For potentially large log files, do not use Files.readAllLines() just because it is convenient. Prefer BufferedReader or Files.lines().


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;

public class LogAnalyzer {
    public static void main(String[] args)
    {
        try
        {
            File file=new File("C:\\Users\\vagrahari\\AndroidStudioProjects\\MyApplication2\\app\\src\\main\\java\\com\\example\\myapplication\\Day4Assignment\\sectionA\\Log.txt");
            if(file.exists())
            {
                System.out.println("File exists");
                BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\vagrahari\\AndroidStudioProjects\\MyApplication2\\app\\src\\main\\java\\com\\example\\myapplication\\Day4Assignment\\sectionA\\Log.txt"));
                String line;
                int count_warning=0;
                int count_info=0;
                int count_error=0;
                int total=0;
                String first_error=null;
                while((line=br.readLine())!=null)
                {
                    if(line.startsWith("WARNING"))
                    {
                        count_warning++;
                    }
                    else if(line.startsWith("INFO"))
                    {
                        count_info++;
                    }
                    else if(line.startsWith("ERROR"))
                    {
                        count_error++;
                        if(first_error==null)
                        {
                            first_error=line;
                        }
                    }
                    total++;
                }

                System.out.println("Total log lines: " + total);
                System.out.println("Warning: "+count_warning);
                System.out.println("info: "+count_info);
                System.out.println("Error: "+count_error);
                System.out.println("First error msg:" + first_error);

            }
            else
            {
                System.out.println("Log file does not exist");
            }


        }
        catch(IOException e)
        {
            e.printStackTrace();
        }



    }
}
