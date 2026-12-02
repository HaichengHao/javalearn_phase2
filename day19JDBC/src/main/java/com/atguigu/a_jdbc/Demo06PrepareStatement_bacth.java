package com.atguigu.a_jdbc;

import com.atguigu.utils.JDBCUtils;
import org.junit.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;

/*
PrepareStatement实现批量添加
 1.注意:
  我们mysql默认情况下是一条一条执行的,如果我们要做批量添加,就会比较慢,所以我们希望一次性将我们想要的数据添加到mysql中,但是mysql默认不会批量添加的,所以想要实现批量添加,我们需要手动开启批量添加操作
2.怎么开启:
  在数据库的url后面加上?rewriteBatchedStatements=true

  a.完整的请求:  请求路径?请求参数
  b.请求参数:都是key = value形式  ,多个键值对之间用&连接
    比如: localhost:8080/web应用名称/某个资源?username=tom&password=123

3.方法:用到PreparedStatement中的方法:
  void addBatch() -> 将一组数据保存起来,给数据打包,放到内存中
  executeBatch() -> 将打包好的数据一起发送给mysql
 */
public class Demo06PrepareStatement_bacth {
    @Test
    public void test01() throws Exception {
        //获取链接
        Connection conn = JDBCUtils.getConnection();
        //准备sql语句
        String sql = "insert into category(cname) values(?)";
        //获取执行平台
        PreparedStatement pst = conn.prepareStatement(sql);
//        pst.setObject(1, "尿不湿");
        for (int i = 1; i < 100; i++) {
            pst.setObject(1,"蔬菜"+i);
            //将数据打包放到内存中
            pst.addBatch();
        }

        //执行批量操作
        pst.executeBatch();

        //关闭资源
        JDBCUtils.close(conn,pst,null);
    }

}
