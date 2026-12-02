package com.atguigu.c_table_vector;

import org.junit.Test;

import java.util.Hashtable;
/*
Hashtable集合
1.概述:是Map接口的实现类
2.特点:
  a.无序
  b.无索引
  c.key唯一,value可重复
  d.线程安全
  e.不能存null
3.数据结构:
  哈希表
4.方法:
  和HashMap一样

Hashtable和HashMap区别:

相同点:元素无序,无索引,key唯一,都是哈希表
不同点:HashMap线程不安全,Hashtable线程安全
         HashMap可以存储null键null值;Hashtable不能
 */

public class Demo01Hashtable {
    @Test
    public void test01(){
        Hashtable<String,String> table = new Hashtable<>();
        table.put("1","张三");
        table.put("2","李四");
        table.put("3","王五");
//        table.put(null,null) 不能存null
        System.out.println(table);
    }
}
