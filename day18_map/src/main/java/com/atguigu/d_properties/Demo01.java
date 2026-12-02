package com.atguigu.d_properties;

import org.junit.Test;

import java.io.InputStream;
import java.util.Properties;
import java.util.Set;

/*
使用场景:用于解析配置文件(xxx.properties     xxx.xml    xxx.yml)

配置文件:存放一些"硬数据"的文件,比如用户名,密码,地址等这些数据我们不能直接放到源码中,将来我们的密码改了,
地址改了,我们不能反复去修改源码,我们需要将这些硬数据放到配置文件中,
到时候我们直接用代码动态读取配置文件中的内容;好处就是将来如果我们修改这些数据,我们直接去配置文件中修改,
不用修改源代码

1.需要在resources资源目录下创建xxx.properties的文件 -> 右键 -> file -> xxx.properties
2.在properties配置文件中配置数据
a.数据都是key=value形式
b.一个键值对写完需要换行写下一对
c.key和value都是字符串的,但是不要加""
d.尽量不要写中文
 */
public class Demo01 {
    @Test
    public void test01() {
        Properties properties = new Properties();
        properties.setProperty("username", "tom");
        properties.setProperty("password", "123456");

        Set<String> set = properties.stringPropertyNames();
        for (String key : set) {
            String value = properties.getProperty(key);
            System.out.println(key + "=" + value);
        }
    }
    @Test
    public void test02() throws Exception {
        Properties properties = new Properties();
         /*
            类名.class -> 获取的是这个类的Class对象
            Class对象中有一个方法:getClassLoader() -> 获取的是类的加载器 -> 返回的是ClassLoader对象
            ClassLoader对象中有一个方法:getResourceAsStream("resources资源目录下的配置文件名"),返回的是InputStream对象
            这种操作可以直接扫描resources资源目录下的配置文件
          */
        InputStream in = Demo01.class.getClassLoader().getResourceAsStream("db.properties");
        //利用load方法将流中的数据加载到Properties集合中

        properties.load(in);

        String username = properties.getProperty("username");
        String pwd = properties.getProperty("passwd");

        System.out.println("username:"+username+"\npassword:"+pwd);
        /*
        username:Niko
        password:123abc
         */


    }
}
