package co.istad.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MyJavaBean {

    @Value("${spring.profiles.active}")
    private String profile;

    @Bean
    public MyData myData2() {
        return new MyData("Tola", 18);
    }

    @Bean
    public MyData myData() {
        if (profile.equals("qa"))
            return new MyData("Dara", 18);
        else if (profile.equals("prod"))
            return new MyData("Khanha", 20);
        else
            return new MyData("Unknown", 0);
    }

}
