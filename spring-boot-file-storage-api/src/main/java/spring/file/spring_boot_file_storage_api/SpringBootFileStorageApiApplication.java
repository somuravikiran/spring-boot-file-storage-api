package spring.file.spring_boot_file_storage_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(FileStorageProperties.class)
public class SpringBootFileStorageApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootFileStorageApiApplication.class, args);
	}

}
