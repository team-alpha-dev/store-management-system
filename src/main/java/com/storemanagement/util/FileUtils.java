package com.storemanagement.util;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {
    private static final ObjectMapper objectMapper=new ObjectMapper();

    public static <T> void writeToFile(String filePath, T data) {
        try{
            File file=new File(filePath);
            File parent=file.getParentFile();

            if(parent==null || !parent.exists() ) {
                parent.mkdirs();
            }
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file,data);



        } catch (IOException e) {
            throw new RuntimeException("Error writing to file: " + filePath, e);
        }
    }


    public static <T> List<T> readListFromFile(String filePath , Class<T> clazz){
        try{
            File file=new File(filePath);

            if(!file.exists()){

                return new ArrayList<>();
            }
            JavaType type=objectMapper.getTypeFactory().constructCollectionType(List.class,clazz);
            return objectMapper.readValue(file,type);



        }   catch (IOException e) {
            throw new RuntimeException("Error reading data from file: " + filePath, e);
        }



        }




}
