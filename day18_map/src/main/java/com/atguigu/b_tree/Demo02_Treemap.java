package com.atguigu.b_tree;

import org.junit.Test;

import java.util.Comparator;
import java.util.TreeMap;

/*
1.概述:是Map接口的实现类
2.特点:
  a.可以对key进行排序
  b.无索引
  c.key唯一,value可重复
  d.线程不安全
3.数据结构:
  红黑树
4.方法:和HashMap一样
5.构造:
  TreeMap() 将key按照自然排序(ASCII码)
  TreeMap(Comparator<? super K> comparator) 将key按照指定的顺序排序
 */
public class Demo02_Treemap {
    @Test
    public void test01() {
        TreeMap<String, String> map = new TreeMap<>();
        map.put("b", "汗滴禾下土");
        map.put("a", "锄禾日当午");
        map.put("c", "谁知盘中餐");
        map.put("d", "粒粒皆辛苦");
        System.out.println(map);
        //{a=锄禾日当午, b=汗滴禾下土, c=谁知盘中餐, d=粒粒皆辛苦}
    }

    @Test
    public void test02() {
        TreeMap<Person, String> map = new TreeMap<>(new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                return o2.getAge()-o1.getAge();
            }
        });
        map.put(new Person("张三", 18), "杭州");
        map.put(new Person("李四", 15), "上海");
        map.put(new Person("王五", 20), "北京");
        System.out.println(map);
        //{Person(name=王五, age=20)=北京, Person(name=张三, age=18)=杭州, Person(name=李四, age=15)=上海}
    }
}
