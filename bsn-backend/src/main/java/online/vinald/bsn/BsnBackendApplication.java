package online.vinald.bsn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BsnBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BsnBackendApplication.class, args);
	}

}
