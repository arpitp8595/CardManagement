package com.employee;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.employee.entity")
@EnableJpaRepositories(basePackages = "com.employee.repository")
@ComponentScan(basePackages = "com.employee")
public class EmployeeSvcApplication implements CommandLineRunner {

	@Autowired
	private EntityManagerFactory entityManagerFactory;

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(EmployeeSvcApplication.class, args);
		System.out.println(">>> Effective ddl-auto: " +
				ctx.getEnvironment().getProperty("spring.jpa.hibernate.ddl-auto"));	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Entities detected by Hibernate: " +
				entityManagerFactory.getMetamodel().getEntities());
	}

}
