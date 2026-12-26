package com.zetpot.files;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class HelloFile {
    public static void main(String[] args) throws IOException{
        
        

        Path path2 = Path.of("example.txt");
        Files.writeString(path2, "Hello, World");
        String content = Files.readString(path2);
        System.out.println(content);

        Files.writeString(path2, "\n Hello, Shakil!", StandardOpenOption.APPEND);
        Files.writeString(path2, "\n How are you?", StandardOpenOption.APPEND);

        //file exists or not
        Path path = Path.of("example.txt");
        
        if(Files.exists(path)){
            System.out.println("File is there");
        } else {
            System.out.println("File is not there");
        }
    }
}
