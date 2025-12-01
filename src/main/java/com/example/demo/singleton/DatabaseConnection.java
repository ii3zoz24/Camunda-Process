package com.example.demo.singleton;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Observer;

//singleton db
//@Component
@Slf4j
@Component
public class DatabaseConnection {

    private static DatabaseConnection databaseConnection;
    private static double i  ;

    public DatabaseConnection(){
        System.out.println("DatabaseConnection created once only!");
    }


    public static DatabaseConnection getInstance(){
        if (Objects.isNull(databaseConnection)){
            databaseConnection = new DatabaseConnection();
            i = Math.random();
        }
        return databaseConnection;
    }

    public double printReference(){
        return i;
    }

    public void save(String str){

    }
}
