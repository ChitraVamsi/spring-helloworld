package in.vamsi;

import org.springframework.stereotype.Component;

@Component("vamsiBean")
public class HelloSpring {

    public void hello() {
        System.out.println("Vamsi says hello");
    }
}
