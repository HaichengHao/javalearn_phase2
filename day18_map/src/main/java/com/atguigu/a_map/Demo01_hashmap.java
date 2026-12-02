package com.atguigu.a_map;

import org.junit.Test;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;



/*Hashmap的介绍和使用
1.概述:是Map接口的实现类
2.特点:
  a.无序
  b.无索引
  c.key唯一,value可重复
  d.线程不安全
  e.可以存null
3.数据结构:
  哈希表
4.方法:
  V put(K key, V value)  -> 添加元素,返回的是被替换的value值
  V remove(Object key)  ->根据key删除键值对,返回的是被删除的value
  V get(Object key) -> 根据key获取value
  boolean containsKey(Object key)  -> 判断集合中是否包含指定的key
  Collection<V> values() -> 获取集合中所有的value,转存到Collection集合中
  Set<K> keySet()->将Map中的key获取出来,转存到Set集合中
  Set<Map.Entry<K,V>> entrySet()->获取Map集合中的键值对,转存到Set集合中
 */

public class Demo01_hashmap {
    @Test
    public void test01(){
        HashMap<String, String> map = new HashMap<>();

        //V put(K key, V value)  -> 添加元素,返回的是被替换的value值

        map.put("b","李四");
        map.put("a","张三");
        map.put("c","王五");
        map.put("c","赵五");
        System.out.println(map);//{a=张三, b=李四, c=赵五}

        //V remove(Object key)  ->根据key删除键值对,返回的是被删除的value
        String c = map.remove("c");

        System.out.println(c);//赵五
        System.out.println(map);//{a=张三, b=李四}

        //V get(Object key) -> 根据key获取value
        String a = map.get("a");
        System.out.println(a);


        //boolean containsKey(Object key)  -> 判断集合中是否包含指定的key

        boolean c1 = map.containsKey("c");
        System.out.println(c1);//false  由于上面已经删除了键为c的键值对 ,所以返回false


        //Collection<V> values() -> 获取集合中所有的value,转存到Collection集合中

        Collection<String> map_svalues = map.values();
        System.out.println(map_svalues);//[张三, 李四]



        // Set<K> keySet()->将Map中的key获取出来,转存到Set集合中

        Set<String> strings = map.keySet();
        System.out.println(strings);//[a, b]

        //Set<Map.Entry<K,V>> entrySet()->获取Map集合中的键值对,转存到Set集合中
        Set<Map.Entry<String, String>> entries = map.entrySet();
        System.out.println(entries);//[a=张三, b=李四]x


    }
}
