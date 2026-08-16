//Build a program for application.log that:
//
//Creates a Path.
//
//Checks whether the file exists.
//
//Prints file size if it exists.
//
//Reads the file using a suitable Files API.
//
//Counts lines containing ERROR.
//
//Prints the count.
//
//Handles a missing file gracefully.
//
//Useful APIs:
//
//Path path = Path.of("application.log");
//Files.exists(path);
//Files.size(path);
//Files.readAllLines(path);
//Files.lines(path);
//
//Explain why readAllLines() may be undesirable for a very large file.
//
//Marks: Path/Files 8, reading strategy 5, error handling 4, explanation 3.

package com.example.myapplication.Day4Assignment.sectionA;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


//class FileInfo
//{
//    public static void main(String[] args) {
//        try{
//            Path path=Path.of("C:\\Users\\vagrahari\\OneDrivee - SOTI Inc\\Desktop\\Java_Programs\\abc.txt");
//            if(Files.exists(path))
//            {
//                System.out.println("YES the path exisit");
//                System.out.println("File size is:"+ Files.size(path));
//                //  String content=Files.readString(path);
//                //  System.out.println(content);
//                List<String>lines =Files.readAllLines(path);
//                // System.out.println(lines);
//                int count=0;
//                for(String curr:lines)
//                {
//                    if(curr.contains("ERROR"))
//                    {
//                        System.out.println(curr);
//                        count++;
//                    }
//                }
//
//                System.out.println("Error count is"+ count);
//
//            }
//            else
//            {
//                System.out.println("No the path doesn't exisit");
//            }
//
//        }
//        catch (IOException e) {
//            e.printStackTrace();
//        }
//
//    }
//}
//
//
//// why readAllLines undesirable?
//// b/c it will load a large file say 5 gb in memory at once . It will consume more memory
////  as well as ram utilisation will be more
