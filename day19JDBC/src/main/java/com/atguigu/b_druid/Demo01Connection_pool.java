package com.atguigu.a_jdbc;

import com.alibaba.druid.pool.DruidDataSource;
import org.junit.Test;

/*
1.问题描述:我们每做一个操作,我们都要获取一条Connection对象,用完之后close销毁,如果频繁创建并销毁就比较耗费内存资源
2.解决方案:
  先找一个容器,预先在里面创建好指定条数的Connection对象,然后使用的时候从容器中获取Connection对象,用完将Connection还回去 -> 池的概念 (连接池,线程池)

3.连接池好几款:
  Druid
  C3P0
  DBCP

4.连接池都有一个共同的接口:
  DataSource

连接池之Druid(德鲁伊)
 1.概述:是一款连接池,是alibaba开发的
2.配置文件:xxx.properties -> druid.properties
  driver=com.mysql.cj.jdbc.Driver
  url=jdbc:mysql://localhost:3306/250717_database4?rewriteBatchedStatements=true
  username=root
  password=root
  initialSize=5
  maxActive=10
  maxWait=1000
3.获取实现类:
  DruidDataSourceFactory.createDataSource(properties集合) -> 也会自动解析配置文件
 */
public class Demo01Connection_pool {
    @Test
    public void test01(){

        DruidDataSource dataSource = new DruidDataSource();

    }
}
