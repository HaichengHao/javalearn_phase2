package com.atguigu.a_reflect;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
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
public class Demo03GetMethod {

    //获取所有方法
    @Test
    public void test06() throws Exception
    {
        Class<Person> personClass = Person.class;
        Method[] declaredMethods = personClass.getDeclaredMethods();
        for (Method declaredMethod : declaredMethods) {
            System.out.println(declaredMethod);
            System.out.println(declaredMethod.getName());

        }
        /*
        public void com.atguigu.a_reflect.Person.setAge(int)
        setAge
        protected boolean com.atguigu.a_reflect.Person.canEqual(java.lang.Object)
        canEqual
        public int com.atguigu.a_reflect.Person.getAge()
        getAge
        private void com.atguigu.a_reflect.Person.show()
        show
        public java.lang.String com.atguigu.a_reflect.Person.getName()
        getName
        public boolean com.atguigu.a_reflect.Person.equals(java.lang.Object)
        equals
        public java.lang.String com.atguigu.a_reflect.Person.toString()
        toString
        public int com.atguigu.a_reflect.Person.hashCode()
        hashCode
        public void com.atguigu.a_reflect.Person.setName(java.lang.String)
        setName
         */
    }


    //获取特定的
    @Test
    public void test07() throws Exception
    {
        Class<Person> personClass = Person.class;

        //反射setName方法
        Method setName = personClass.getDeclaredMethod("setName", String.class);
        System.out.println(setName);
        //public void com.atguigu.a_reflect.Person.setName(java.lang.String)


        //已经拿到方法，那就尝试调用
        //先根据构造创建一个对象
        Constructor<Person> declaredConstructor = personClass.getDeclaredConstructor();
        Person p1 = declaredConstructor.newInstance();//相当于创建了一个空对象
        setName.invoke(p1,"张三");

        //反射getName方法
        Method getName = personClass.getDeclaredMethod("getName");
        Object o = getName.invoke(p1);
        System.out.println(o);//张三
    }

    @Test
    public void test08() throws Exception
    {
        Class<Person> personClass = Person.class;
        Method show =  personClass.getDeclaredMethod("show");
        show.setAccessible(true);//解除私有权限
        Constructor<Person> dclzz = personClass.getDeclaredConstructor();
        Person p = dclzz.newInstance();
        show.invoke(p);
    }
}
