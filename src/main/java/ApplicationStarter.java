/*import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;*/
public class ApplicationStarter {
    public static void main(String[] args) {
        // 这里可以编写一些初始化代码
        System.out.println("Application started!");
        // 如果需要启动嵌入式Tomcat，可以在这里进行配置
/*        String webappDirLocation = "src/main/webapp/";
        Tomcat tomcat = new Tomcat();

        try {
            String webPort = System.getenv("PORT");
            if(webPort == null || webPort.isEmpty()) {
                webPort = "8080";
            }
            tomcat.setPort(Integer.valueOf(webPort));

            tomcat.addWebapp("/", new File(webappDirLocation).getAbsolutePath());

            System.out.println("configured app URL http://localhost:" + webPort + "/");
            tomcat.start();
            tomcat.getServer().await();
        } catch (LifecycleException e) {
            e.printStackTrace();
        }*/
        // 这部分代码适用于需要嵌入式Tomcat的情况
        // new Tomcat().start();
    }
}
