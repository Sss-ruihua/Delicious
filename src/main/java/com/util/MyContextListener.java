package com.util;
/**
 * @Description 监听侦：用于解决tomcat停止出现内存泄漏。
 * @Author ICHENY
 * 用于解决tomcat警告信息
 */

import com.mysql.jdbc.AbandonedConnectionCleanupThread;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.sql.DriverManager;
import java.sql.SQLException;
public class MyContextListener implements ServletContextListener{
    @Override
    public void contextInitialized(ServletContextEvent arg0) {
    }
    @Override
    public void contextDestroyed(ServletContextEvent arg0) {
        try {
            while(DriverManager.getDrivers().hasMoreElements()) {
                DriverManager.deregisterDriver(DriverManager.getDrivers().nextElement());
            }
            AbandonedConnectionCleanupThread.shutdown();
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
