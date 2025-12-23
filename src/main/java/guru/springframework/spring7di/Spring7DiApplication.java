package guru.springframework.spring7di;

import guru.springframework.spring7di.controllers.MyController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Spring7DiApplication {

    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(Spring7DiApplication.class, args);
        MyController controller = ctx.getBean(MyController.class);
        System.out.println("Spring7DiApplication started");
        System.out.println(controller.sayHello());
    }

}
