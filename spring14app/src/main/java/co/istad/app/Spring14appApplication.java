package co.istad.app;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import static java.lang.IO.*;

@EnableConfigurationProperties
@SpringBootApplication
@Slf4j
//@RequiredArgsConstructor
public class Spring14appApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Spring14appApplication.class, args);
	}

	// 1. Declare dependency (required)
	private final MyFirstBean bean;

	private MyFirstBean bean2; // optional

	// 2. Inject dependency (constructor-based)
	public Spring14appApplication(MyFirstBean bean) {
		this.bean = bean;
	}

	@Autowired
	public void setBean2(MyFirstBean bean2) {
		this.bean2 = bean2;
	}

	@Override
	public void run(String... args) throws Exception {
		bean.sayHello();
		bean2.sayHello();
		IO.println(bean);
		IO.println(bean2);
	}
}
