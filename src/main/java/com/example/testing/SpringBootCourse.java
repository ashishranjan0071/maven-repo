package com.example.testing;

public class SpringBootCourse implements Course{
    @Override
    public boolean coursePurchased(){
        System.out.println("springBoot course purchased");
        return true;
    }
}
