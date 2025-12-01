package com.example.demo.singleton;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class SingletonService {
//    @Autowired
//    private DatabaseConnection db;

    public void testSingleton(){
        DatabaseConnection instance = DatabaseConnection.getInstance();
    }


    public static void main(String[] args) {
        DatabaseConnection instance = DatabaseConnection.getInstance();
        DatabaseConnection instance2 = DatabaseConnection.getInstance();
        DatabaseConnection instance3 = DatabaseConnection.getInstance();
        DatabaseConnection instance4 = DatabaseConnection.getInstance();

        log.info("instance  is {}",instance.printReference());
        log.info("instance2  is {}",instance2.printReference());
        log.info("instance3  is {}",instance3.printReference());
        log.info("instance4  is {}",instance4.printReference());
    }
}
