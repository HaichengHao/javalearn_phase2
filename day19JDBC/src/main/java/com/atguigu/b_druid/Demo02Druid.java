package com.atguigu.b_druid;

import com.atguigu.utils.DruidUtils;
import org.junit.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Demo02Druid{
    @Test
    public void insert() throws Exception{
        Connection conn = DruidUtils.getConnection();
        String sql = "insert into category (cname) values (?)";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setObject(1,"蔬菜102");
        pst.executeUpdate();
        DruidUtils.close(conn,pst,null);
    }
}
