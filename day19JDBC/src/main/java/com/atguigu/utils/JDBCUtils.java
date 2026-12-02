package com.atguigu.utils;


import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

//抽取工具类

public class JDBCUtils {
    //构造私有化
    private JDBCUtils() {
    }

    private static String url;
    private static String username;
    private static String password;

    //由于注册驱动，准备数据库URL,用户名，密码只需要最先初始化，只初始化一次，所以放到static中
    static {
        //这次采用之前讲的类似于python中env文件配置的properties文件加载方式

        //获取配置文件以及参数设置
        try {

            Properties properties = new Properties();
            InputStream in = JDBCUtils.class.getClassLoader().getResourceAsStream("druid.properties");
            try {
                properties.load(in);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            //注册驱动,准备链接所需参数
            Class.forName(properties.getProperty("driverclass"));
            url = properties.getProperty("url");
            username = properties.getProperty("username");
            password = properties.getProperty("password");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    public static Connection getConnection() throws Exception {
        Connection connection = DriverManager.getConnection(url, username, password);
        return connection;
    }

    public static void close(Connection connection, Statement st, ResultSet rs) {
        if (st != null) {
            try {
                st.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
}
