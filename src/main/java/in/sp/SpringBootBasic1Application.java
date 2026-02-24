package in.sp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication

public class SpringBootBasic1Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBasic1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		myclass().printhello("Hello");
	}
	
	@Bean
	 MyClass myclass() {
		return new MyClass();
	}
	
	
	

}
