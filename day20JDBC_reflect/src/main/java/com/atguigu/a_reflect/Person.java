package com.atguigu.a_reflect;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Person {
    private String name;
    private int age;
    //单独加的私有构造
    private Person(String name){
        this.name = name;
    }
    //单独加一个私有方法
    private void show(){
        System.out.println("show...");
    }
}
