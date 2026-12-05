package com.atguigu.c_customannotation;

//@Book(bookName = "蜡笔小新",author = {"臼井仪人","其他"},price = 19)
//public class BookShelf {
//
//}

/*
注解注意事项:
      1.空注解可以直接使用->空注解就是注解中没有任何的属性
      2.不同的位置可以使用一样的注解,但是同样的位置不能使用一样的注解
      3.使用注解时,如果此注解中有属性,注解中的属性一定要赋值,如果有多个属性,用,隔开
        如果注解中的属性有数组,使用{}
      4.如果注解中的属性值有默认值,不用重新赋值,反之必须赋值
      5.如果注解中只有一个属性,并且属性名叫value,那么使用注解的时候,属性名不用写,直接写值
        (包括单个类型,还包括数组)
 */


@Book1("活着")
public class BookShelf{
    @Book1("人生")
    public void show(){

    }
}