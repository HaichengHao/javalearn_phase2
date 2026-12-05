package com.atguigu.b_annotation;

@SuppressWarnings("all") //消除全部警告
public class Person {
    @Deprecated  //用Deprecated修饰,调用时候回提示有划掉的线,跟fastapi中很像
    public void eat(){
        System.out.println("吃饭");
    }
}
