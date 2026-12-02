package com.atguigu.a_jdbc;

import com.atguigu.utils.JDBCUtils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

//防止注入
/*
之前在mysqllearn中的9sql语句参数化,30sql语句参数化中有讲
 */
public class Demo04 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        //输入用户名和密码
        System.out.println("输入用户名");
        String username = scanner.nextLine();
        System.out.println("输入密码");
        String password = scanner.nextLine();

        Connection conn = JDBCUtils.getConnection();
        String sql1 = "select * from user where username = '"+username+"' and password = '"+password+"'";  //但是这样会有sql注入问题!需要解决
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql1);
        if(rs.next()){
            System.out.println("登录成功");

        }else {
            System.out.println("登录失败");
        }

        //关闭资源
        JDBCUtils.close(conn,st,rs);
    }
}
