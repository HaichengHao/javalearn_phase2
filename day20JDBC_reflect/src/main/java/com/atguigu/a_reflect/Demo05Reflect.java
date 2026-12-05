package com.atguigu.a_reflect;

import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Properties;

public class Demo05Reflect {
    @Test
    public void test01() throws Exception {
        //1.解析配置文件
        Properties properties = new Properties();
        InputStream in = Demo05Reflect.class.getClassLoader().getResourceAsStream("reflect.properties");
        properties.load(in);

        //2.获取类的全限定名和方法名
        String className = properties.getProperty("classname");
        String methodName = properties.getProperty("methodname");

        //3.根据获取出来的classname创建class对象
        Class<?> aClass = Class.forName(className);
        System.out.println(aClass);

        //4.获取方法
        Method method = aClass.getMethod(methodName);
        //5.通过method对象创建对象
        Object obj = aClass.newInstance();
        method.invoke(obj);




    }
}
