package in.vamsi;

import in.vamsi.configurations.ApplicationConfig;
import in.vamsi.looseCoupling.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ApplicationMain {

    public static void main(String[] args) {

//        HelloSpring helloSpring = new HelloSpring();
//        helloSpring.hello();

        // Without Annotations Run cheshunna project ni
        // resources lo applicationBean xml file create chesi, configuration website lo download cheskoni
                // and xml file lo bean create chestham manual ga class name ki

        // appContext ni aa specific xml nundi create chey ani chepthunam
//        ApplicationContext applicationContext =
//                new ClassPathXmlApplicationContext( "applicationBeanConfig.xml");

        // Ikkada manam object create cheyali anukunte use applcontext.getBean
//        HelloSpring helloSpring= (HelloSpring) applicationContext.getBean("helloBean"); // passing the =id) which is created in xml file , and that obejct typecast
//        helloSpring.hello();




//        // Spring ye objects create cheskodam
//
//        UserService userService = (UserService) applicationContext.getBean("userServiceEmailBean"); // manam xml lo ichina id ni ikkada pass chestham
//        userService.notify("VamsiChitra");
//
//        UserService userService1 = (UserService) applicationContext.getBean("userServiceSMSBean"); // manam xml lo ichina id ni ikkada pass chestham
//        userService1.notify("VamsiChitra");


        // Paina XML Based application context ayipoyindhi...
        //Now
        // Annotation Based Application Context

        System.out.println("Before creating Application Context {Bean LifeCycle}`   ");
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(ApplicationConfig.class);

//        HelloSpring helloSpring= (HelloSpring) applicationContext.getBean("vamsiBean"); // passing the =id) which is created in xml file , and that obejct typecast
//        helloSpring.hello();
//
//
//        UserService userService = (UserService) applicationContext.getBean("userService");
//        userService.notify("Vamsi");

        // Bean

        BeanSampleClass beanSampleClass = applicationContext.getBean(BeanSampleClass.class);
        beanSampleClass.doTask();

        System.out.println("Last line of application context");
    }
}
