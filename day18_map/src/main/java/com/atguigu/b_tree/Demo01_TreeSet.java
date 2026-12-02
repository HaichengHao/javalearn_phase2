package com.atguigu.b_tree;

import org.junit.Test;

import java.util.Comparator;
import java.util.TreeSet;

/*
1.概述:是Set接口的实现类
2.特点:
  a.可以对元素进行排序
  b.无索引
  c.元素不可重复
  d.线程不安全
3.数据结构:
  红黑树
4.方法:和HashSet一样
5.构造:
  TreeSet() :对元素进行自然排序(ASCII码值)
  TreeSet(Comparator<? super E> comparator) :按照指定规则排序
 */
public class Demo01_TreeSet {
    @Test
    public void test01() {
        TreeSet<String> set = new TreeSet<>();
        set.add("b.曲项向天歌");
        set.add("a.鹅鹅鹅");
        set.add("d.红掌拨清波");
        set.add("c.白毛浮绿水");
        System.out.println(set);
    }

    @Test
    public void test02() {
        TreeSet<Person> set = new TreeSet<>(new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                return o1.getAge()-o2.getAge();
            }
        });
        set.add(new Person("张三", 18));
        set.add(new Person("李四", 15));
        set.add(new Person("王五", 20));
        System.out.println(set);
    }
}
