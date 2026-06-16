package in.vamsi.configurations;

import in.vamsi.BeanSampleClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "in.vamsi")
public class ApplicationConfig {

    // Application Config lo  ye ye folders loki velli nuv beans kosam vethakali ani define chestham

    // ikkada beans craete cheskochu

    @Bean(initMethod = "start",destroyMethod = "stop")
    public BeanSampleClass beanSampleClass(){
        return new BeanSampleClass();
    }

}
