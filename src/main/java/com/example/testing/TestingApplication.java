package com.example.testing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication

class joro{
    public int jor(int first, int second){
        return first+second;
    } 
}
class even_odd{
    int num1, num2;
    even_odd(int num1, int num2){
        this.num1 = num1;
        this.num2 = num2;
    }
    int even_odd_result(){
        return num1/num2;
    }
}
public class TestingApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(TestingApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(TestingApplication.class);
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }
}
