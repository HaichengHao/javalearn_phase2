package com.atguigu.a_jdbc;

import com.atguigu.utils.JDBCUtils;
import org.junit.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/*
1.概述:PreparedStatement是一个接口
      PreparedStatement extends Statement
2.获取:Connection中的方法
  PreparedStatement preparedStatement(sql)
3.特点:
  支持sql语句中使用?占位符  -> sql语句中只要是写[表中的数据],都可以用?占位
4.给?赋值 -> PreparedStatement方法
  setInt(指定给第几个?赋值,具体赋的什么值)
  setString(指定给第几个?赋值,具体赋的什么值)
  setObject(指定给第几个?赋值,具体赋的什么值)
5.执行sql:
  int executeUpdate() 针对于增删改操作的
  ResultSet executeQuery() 针对于查询,返回的是结果集
 */
public class Demo05PreparedStatement {

    @Test
    //增加操作
    public void insert() throws Exception {
        Connection conn = JDBCUtils.getConnection();
        String sql = "insert into user (username,password) values (?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setObject(1, "zhangsan");
        ps.setObject(2, "555");
        ps.executeUpdate();
        JDBCUtils.close(conn, ps, null);
    }

    //更新操作
    @Test
    public void update() throws Exception {
        Connection conn = JDBCUtils.getConnection();
        String sql = "update user set username=?,password=? where id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setObject(1, "zhangsan");
        ps.setObject(2, "555");
        ps.setInt(3,1);
        ps.executeUpdate();
        JDBCUtils.close(conn, ps, null);

    }

    //删除操作
    @Test
    public void delete() throws Exception {
        Connection conn = JDBCUtils.getConnection();
        String sql = "delete from user where uid = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setObject(1, 5);
        ps.executeUpdate();
        JDBCUtils.close(conn, ps, null);
    }

    //查询操作
    @Test
    public void select() throws Exception {
        Connection conn = JDBCUtils.getConnection();
        String sql = "select * from user";
        PreparedStatement ps = conn.prepareStatement(sql);
        //ps.setObject(1, 5);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            int uid = rs.getInt("uid");
            String name = rs.getString("username");
            String pwd = rs.getString("password");
            System.out.println(uid + " " + name + " " + pwd);
        }
        JDBCUtils.close(conn, ps, rs);
    }
}
