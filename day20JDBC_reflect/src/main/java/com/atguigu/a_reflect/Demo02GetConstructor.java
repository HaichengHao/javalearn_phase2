package com.atguigu.a_reflect;

import org.junit.Test;

import java.lang.reflect.Constructor;

//利用反射获取构造
/*
Class类中的方法:
  Constructor<?>[] getDeclaredConstructors() 获取所有的构造包括public以及private
  Constructor<T> getDeclaredConstructor(Class<?>... parameterTypes) 获取指定构造,包括public以及private
                                        parameterTypes:参数类型的class对象

Constructor类中的方法:
  T newInstance(Object... initargs)  : 根据构造创建对象
               initargs:为构造方法的参数传递的实参

AccessibleObject类:Constructor, Field, Method 都是它的子类
  void setAccessible(boolean flag)  -> flag如果为true,就是解除私有权限 -> 暴力反射
 */
public class Demo02GetConstructor {
    @Test
    public void test01() throws Exception{
        Class<Person> pClass = Person.class;
        Constructor<?>[] dc = pClass.getDeclaredConstructors();//拿到所有的构造
        for (Constructor<?> constructor : dc) {
            System.out.println(constructor);
        }
        /*
        public com.atguigu.a_reflect.Person(java.lang.String,int) 有参构造
        private com.atguigu.a_reflect.Person(java.lang.String) Person类中写的私有构造
        public com.atguigu.a_reflect.Person()  空参构造

         */
    }

    @Test
    public void test02() throws Exception{
        Class<Person> pClass = Person.class;
        Constructor<Person> dc = pClass.getDeclaredConstructor();//注意是getDeclaredConstructor没有s,这样只能得到无参构造

        System.out.println(dc);
        //public com.atguigu.a_reflect.Person() 这样只能拿到无参构造!
        
        //创建对象(创建实例)
        Person person = dc.newInstance();
        //tips:↑相当于Person person = new Person()

        System.out.println(person);
        //tips:相当于直接输出对象名,默认调用toString
        //Person(name=null, age=0)
        //由于现在是无参构造,所以拿不到


    }

    @Test
    public void test03() throws Exception{
        Class<Person> pClass = Person.class;
        //创建实例
        Constructor<Person> dc = pClass.getDeclaredConstructor(String.class, int.class);

        Person p1= dc.newInstance("张三", 18);//相当于Person p1 = new Person("张三",18)
        System.out.println(p1);
        //Person(name=张三, age=18)

    }

    //注意test04会报错
    @Test
    public void test04() throws Exception{
        Class<Person> pClass = Person.class;
        //获取私有的构造
        Constructor<Person> dc = pClass.getDeclaredConstructor(String.class);
        Person p1 = dc.newInstance("张三");
        System.out.println(p1);
        //报错,为啥呢,因为是私有的,这相当于直接new了一个私有的,这样不行
    }
    //test05解决test04的问题
    @Test
    public void test05() throws Exception{
        Class<Person> pClass = Person.class;
        Constructor<Person> dc = pClass.getDeclaredConstructor(String.class);
        dc.setAccessible(true);//解除私有权限
        Person p1 = dc.newInstance("张三");
        System.out.println(p1);
        //Person(name=张三, age=0)
    }

}
