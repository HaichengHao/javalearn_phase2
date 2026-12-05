package com.atguigu.a_reflect;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
/*
1.Class类中的方法:
  Method[] getDeclaredMethods() 获取全部方法包括public以及private
  Method getDeclaredMethod(String name, Class<?>... parameterTypes)  获取指定方法
                           name:代表的是方法名
                           parameterTypes:方法参数类型的class对象

2.Method类中的方法:
  Object invoke(Object obj, Object... args) 执行方法
                obj:对象
                args:为方法赋的实参
                返回值Object:接收的是被调用方法的返回值,如果方法没有返回值,会返回null,此时我们不需要返回值接收
 */
public class Demo04GetField{
    @Test
    public void test06() throws Exception
    {
        Class<Person> personClass = Person.class;
        Field[] declaredFields = personClass.getDeclaredFields();
        System.out.println(declaredFields);
        //[Ljava.lang.reflect.Field;@6d00a15d
        for (Field declaredField : declaredFields) {
            System.out.println(declaredFields);
        }


    }
    
    
    @Test
    public void test07() throws Exception
    {
        Class<Person> personClass = Person.class;
        Field name = personClass.getDeclaredField("name");
        name.setAccessible(true);
        Constructor<Person> declaredConstructor = personClass.getDeclaredConstructor();
        Person person = declaredConstructor.newInstance();

        name.set(person,"张三");
        System.out.println(name.get(person));//张三

    }
}
