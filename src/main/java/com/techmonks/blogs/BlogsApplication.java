package com.techmonks.blogs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class BlogsApplication {

	static void main(String[] args) {
		SpringApplication.run(BlogsApplication.class, args);
	}

}
