package com.atguigu.a_reflect;

import org.junit.Test;

/*
1.反射概述:用于解剖class对象的技术
2.能从class对象中解剖出啥来:
   a.解剖出属性 -> 赋值取值
   b.解剖出构造 -> new对象
   c.解剖出方法 -> 调用执行
3.反射怎么学:
  a.知道反射是解剖谁的,能解剖出啥来,然后解剖出来之后怎么用
  b.将反射知识看成是一套纯api来学
  c.根据涛哥设计的案例,体会反射代码的灵活性,通用性

4.学反射之前第一步要干啥呀?
    获取class对象

获取反射的方式:
1.方式1:调用Object中的getClass()
2.方式2:jvm为基本类型以及引用类型都提供一个共同的静态属性
       class -> 比如int.class    Person.class   String.class 等
3.方式3:利用Class类中的静态方法 -> forName()
       Class.forName("类的全限定名")   -> 所谓的类的全限定名就是包名.类名
 */
public class Demo01Reflect {
    @Test
    public void test01() throws Exception{

        //方式1
        Person p1 = new Person();
        Class<? extends Person> aClass = p1.getClass();
        System.out.println(aClass);
        //class com.atguigu.a_reflect.Person


        System.out.println("====================");

        //方式2
        Class<Person> personClass = Person.class;
        System.out.println(personClass);

        System.out.println("====================");

        //方式3
        Class<?> aClass1 = Class.forName("com.atguigu.a_reflect.Person");
        System.out.println(aClass1);


        //important:类对象在内存中只有一个
        System.out.println(aClass1==personClass);  //true,说明是同一个对象
    }
}
