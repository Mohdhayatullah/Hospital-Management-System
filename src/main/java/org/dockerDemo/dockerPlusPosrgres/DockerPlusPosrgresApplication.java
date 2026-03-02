package org.dockerDemo.dockerPlusPosrgres;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class DockerPlusPosrgresApplication {

	public static void main(String[] args) {
//		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));// temporary
		SpringApplication.run(DockerPlusPosrgresApplication.class, args);
	}

}
