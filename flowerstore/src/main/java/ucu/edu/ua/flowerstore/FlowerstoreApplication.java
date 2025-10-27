package ucu.edu.ua.flowerstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "ucu.edu.ua")
public class FlowerstoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowerstoreApplication.class, args);
    }
}
