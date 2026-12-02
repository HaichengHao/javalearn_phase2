package com.atguigu.a_map;

import org.junit.Test;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/*
1.LinkedHashMap概述:是HashMap的子类
2.特点:
  a.有序
  b.无索引
  c.key唯一,value可重复
  d.线程不安全
3.数据结构:
  哈希表+双向链表
4.使用:和HashMap一样
 */

public class Demo02_Linkedhashmap {
    @Test
    public void test01(){
        LinkedHashMap<String,String> map = new LinkedHashMap<>();
        map.put("b","李四");
        map.put("a","张三");
        map.put("c","王五");
        map.put("c","赵五");
        System.out.println(map);//{b=李四, a=张三, c=赵五}  可以看到它是有序的


    }


    //遍历方式
    //方式1:获取key,根据key再获取value
    //Set<K> keySet()->将Map中的key获取出来,转存到Set集合中
    @Test
    public void test02(){
        LinkedHashMap<Object, Object> map = new LinkedHashMap<>();
        map.put("b","李四");
        map.put("a","张三");
        map.put("c","王五");
        Set<Object> objects = map.keySet();
        System.out.println(objects);//[b, a, c]

        for (Object object : objects) {
            System.out.println(map.get(object));
        }

    }

    //方式2:同时获取key和value

    @Test
    public void test03(){
        LinkedHashMap<String,String> map = new LinkedHashMap<>();
        map.put("b","李四");
        map.put("a","张三");
        map.put("c","王五");

        Set<Map.Entry<String,String>> entries = map.entrySet();
        System.out.println(entries);
        for (Map.Entry<String, String> entry : entries) {
            System.out.println(entry.getKey()+"="+entry.getValue());
        }
        /*
        [b=李四, a=张三, c=王五]
        b=李四
        a=张三
        c=王五
         */
    }


    /*
    Map存储自定义对象时如何保证key唯一
    1.注意:Set集合存储元素都是存到了map集合的key的位置,所以Set集合保证元素唯一和Map集合保证key唯一的方式一样
      key需要重写hashCode和equals方法
    2.去重复过程:
      先比较key的哈希值,再比较key的内容
      如果哈希值不一样,存
      如果哈希值一样,内容不一样,存
      如果哈希值一样,内容也一样,去重复(value覆盖)
     */
    @Test
    public void test05(){
        HashMap<Person, String> map = new HashMap<>();
        map.put(new Person("张三",12),"河北");
        map.put(new Person("李四",18),"山西");
        map.put(new Person("王五",20),"内蒙古");
        map.put(new Person("赵六",19),"陕西");
        map.put(new Person("赵六",19),"广西");

        System.out.println(map);


    }


    /*
    需求:用Map集合统计字符串中每一个字符出现的次数
    步骤:
      1.指定一个字符串
      2.创建一个map集合,key指定为String代表字符,value为Integer代表字符个数
      3.遍历字符串,用每一个字符去判断,Map中是否包含字符
      4.如果不包含,将字符和1存到map中
      5.如果包含,根据字符将对应的value获取出来,让其+1,并重新存入
      6.输出map
     */

    @Test
    public void test06() {
        //1.指定一个字符串
        String s = "adfasdfas";
        //2.创建一个map集合,key指定为String代表字符,value为Integer代表字符个数
        HashMap<String, Integer> map = new HashMap<>();
        //3.遍历字符串,用每一个字符去判断,Map中是否包含字符
        char[] chars = s.toCharArray();
        for (char c : chars) {
            String key = c + "";
            //4.如果不包含,将字符和1存到map中
            if (!map.containsKey(key)) {
                map.put(key, 1);
            } else {
                //5.如果包含,根据字符将对应的value获取出来,让其+1,并重新存入
                Integer value = map.get(key);
                value++;
                map.put(key, value);
            }
        }
        //6.输出map
        System.out.println(map);
    }
}
