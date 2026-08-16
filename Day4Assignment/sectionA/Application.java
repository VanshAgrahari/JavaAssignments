//
//package com.example.myapplication.Day4Assignment.sectionA;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.util.Optional;
//import java.util.stream.Stream;
//
//public class Application {
//    public static void main(String[] args)
//    {
//        try{
//            Path path=Path.of("C:\\Users\\vagrahari\\AndroidStudioProjects\\MyApplication2\\app\\src\\main\\java\\com\\example\\myapplication\\Day4Assignment\\sectionA\\Log.txt");
//            if(Files.exists(path))
//            {
//                System.out.println("File exists");
//                // count total lines
//
//                try(Stream<String>lines=Files.lines(path))
//                {
//                    System.out.println("Total lines are"+lines.count());
//
//                }
//                long infocount;
//                try(Stream<String>lines=Files.lines(path))
//                {
//                    infocount=lines.filter(line->line.startsWith("INFO")).count();
//
//                }
//
//                long warningcount;
//                try(Stream<String>lines=Files.lines(path))
//                {
//                    warningcount=lines.filter(line->line.startsWith("WARNING")).count();
//
//                }
//
//                long errorcount;
//                try(Stream<String>lines=Files.lines(path))
//                {
//                    errorcount=lines.filter(line->line.startsWith("ERROR")).count();
//
//                }
//
//                Optional<String>mostrecent;
//                try(Stream<String>lines=Files.lines(path))
//                {
//                    mostrecent=lines.filter(line->line.startsWith("ERROR"))
//                            .reduce((first,second)->second);
//
//                }
//
//                System.out.println("INFO lines: "+infocount);
//                System.out.println("ERROR lines: "+errorcount);
//                System.out.println("WARNING lines: "+warningcount);
//                System.out.println("Recent error:" + mostrecent.get());
//
//
//            }
//            else
//            {
//                System.out.println("File does not exist");
//
//
//            }
//
//
//
//
//        }
//        catch (IOException e)
//        {
//            e.printStackTrace();
//
//        }
//
//    }
//}
