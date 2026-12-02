package com.atguigu.a_jdbc;

import org.junit.Test;

import java.sql.*;

public class Demo01JDBC {
    @Test
    public void test01() throws SQLException, ClassNotFoundException {
        /*
           1.注册驱动:DriverManager
             static void registerDriver(Driver driver)  注册驱动
             a.参数Driver:  Driver是一个接口,需要传递实现类
               Driver接口的实现类:com.mysql.cj.jdbc.Driver

           2.写法:DriverManager.registerDriver(new Driver()) -> 其实不推荐
             new Driver之后里面的静态代码块会执行,静态代码块里面有注册驱动的代码
             所以,如果我们自己这么写,会注册两次

           3.推荐注册驱动的写法:用反射
             Class.forName("com.mysql.cj.jdbc.Driver");传递类的全限定名(包名.类名)
             这句话是获取指定类的Class对象的,一旦获取Class对象,这个类也会自动加载到内存
             这个类一旦加载到内存,静态代码块就会执行,静态代码块里面有注册驱动的代码,直接注册
         */

        //1注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");

        //2获取链接
        String url = "jdbc:mysql://localhost:43306/JDBC_LEARN?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8";
        String username = "root";
        String password = "123456";

        Connection conn = DriverManager.getConnection(url, username, password);

        System.out.println(conn);
        //com.mysql.cj.jdbc.ConnectionImpl@4ac3c60d


        //CURD操作

        //3准备sql 增操作
        String sql = "insert into user (username,password) values('tom','111')";

        //4获取执行平台Statement
        //a.获取:Connection中的方法
        // Statement createStatement

        //类比cursor = conn.cursor()
        Statement statement = conn.createStatement();

        //5执行statement中的方法,可以类比python中创建cursor,然后用cursor.execute(sql)一样
        //int executeUpdate(sql)针对增删改操作的
        //Result executeQuery(sql)针对于查询，返回的是结果集

        statement.executeLargeUpdate(sql);





        //实现增删改查操作

        String sql1 = "insert into user (username,password) values('jerry','qwer')";
        String sql2 = "delete from user where username='tom'";
        String sql3 = "update user set password='qqq' where username='tom'";

        statement.executeUpdate(sql1);
        statement.executeUpdate(sql2);
        statement.executeUpdate(sql3);


        //查询操作
        /*
        1.用到的方法:Statement中的方法
          ResultSet executeQuery(sql) 针对于查询,返回的是结果集

        2.ResultSet接口:代表的是结果集,存放查询出来的数据
          a.next() 判断有没有下一个结果
          b.int getInt(int columnIndex) 获取int型数据的,指定的第几列->获取第几列的数据就写几
            int getInt(String columnLabel) 获取int型数据的,指定的是列名
            String getString(int columnIndex) 获取varchar类型数据的,指定的第几列
            String getString(String columnLabel) 获取varchar类型数据的,指定的是列名

            Object getObject(int columnIndex)  指定第几列
            Object getObject(String columnLabel)  指定列名
         */
        String sql4 = "select * from user";
        ResultSet resultSet = statement.executeQuery(sql4);
        System.out.println(resultSet);
        //com.mysql.cj.jdbc.result.ResultSetImpl@647fd8ce

        //处理查询结果
        while (resultSet.next()){
            String uname = resultSet.getString("username");
            String passwd = resultSet.getString("password");
            System.out.println(uname+" "+passwd);
        }
        //jerry qwer



        //关闭资源
        resultSet.close(); //<--这是查询结果集关闭!!
        statement.close();
        conn.close();







    }
}
