package com.atguigu.a_jdbc;

import com.atguigu.utils.JDBCUtils;
import org.junit.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Demo03 {
    @Test
    public void test01() throws Exception {
        //获取链接
        Connection conn = JDBCUtils.getConnection();

        //准备sql
        String sql1 = "insert into user(username,password) values('jerry','123456')";
        String sql2 = "select last_insert_id()";  //获取最新的一条数据
        //获取执行平台
        Statement statement = conn.createStatement();
        statement.executeUpdate(sql1);
        ResultSet resultSet = statement.executeQuery(sql2);
        while (resultSet.next()) {
            int id = resultSet.getInt(1);//获取第一列数据,查出来是个伪表，只有一行一列
            System.out.println(id);
        }
        JDBCUtils.close(conn,statement,resultSet);



    }
}
