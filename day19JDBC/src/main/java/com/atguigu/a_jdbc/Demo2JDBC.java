package com.atguigu.a_jdbc;

import com.atguigu.utils.JDBCUtils;
import org.junit.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Demo2JDBC {
    @Test
    public void  insert() throws Exception{
        //获取链接
        Connection CONN = JDBCUtils.getConnection();

        //准备sql
        String sql = "insert into user(username,password) values('niko','66668888')";
        //获取执行平台statement,(其实就是python中的cursor)
        Statement stmt = CONN.createStatement();
        stmt.executeUpdate(sql);

        //调用Utils关闭资源,由于本次是增删改操作，不涉及到查询，所以不用结果集,可以设置为null
        JDBCUtils.close(CONN,stmt,null);

    }

    @Test
    public void  update() throws Exception{
        Connection CONN = JDBCUtils.getConnection();
        String sql = "update user set username='nikofox' where uid=8";
        Statement stmt = CONN.createStatement();
        stmt.executeUpdate(sql);
        JDBCUtils.close(CONN,stmt,null);
    }

    @Test
    public void  delete() throws Exception{
        Connection CONN = JDBCUtils.getConnection();
        String sql = "delete from user where uid=8";
        Statement stmt = CONN.createStatement();
        stmt.executeUpdate(sql);
        JDBCUtils.close(CONN,stmt,null);
    }

    @Test
    public void select() throws Exception{
        Connection CONN = JDBCUtils.getConnection();
        String sql = "select * from user where uid=8";
        Statement stmt = CONN.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while(rs.next()){
            System.out.println(rs.getString("username"));
        }
        JDBCUtils.close(CONN,stmt,rs);
    }

}
