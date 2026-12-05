package com.atguigu.b_annotation;

import org.junit.Test;
/*
1.引用数据类型:
  类 数组 接口 枚举 注解 Record

2.jdk1.5版本出现的->一个引用数据类型
       和类,接口,枚举是同一个层次的

       引用数据类型:类 数组  接口 枚举 注解  Record
3.作用:
        说明:对代码进行说明,生成API文档

        检查:检查代码是否符合条件   @Override(会用) @FunctionalInterface

        分析:对代码进行分析,起到了代替配置文件的作用(会用)

4.JDK中的注解:
        @Override  ->  检测此方法是否为重写方法
           jdk1.5版本,支持父类的方法重写
           jdk1.6版本,支持接口的方法重写
        @Deprecated -> 方法已经过时,不推荐使用
                       调用方法的时候,方法上会有横线,但是能用
        @SuppressWarnings->消除警告  @SuppressWarnings("all")

 结合fastapi学习中的pydantic注解学习
 */
public class Demo01Annotaion {
    @Test
    public void test01(){
        Person person = new Person();
        person.eat();
    }
}
