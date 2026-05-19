package com.example.sprint_test;

import com.example.sprint_test.service.PrototypeService;
import com.example.sprint_test.service.SingletonService;
import com.example.sprint_test.service.TestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication()
public class SprintTestApplication {

	private static final Logger log = LoggerFactory.getLogger(SprintTestApplication.class);

	public static void main(String[] args) throws InterruptedException {
		ConfigurableApplicationContext context = SpringApplication.run(SprintTestApplication.class, args);

		//TestController testController = context.getBean("testController", TestController.class);

		//testController.someMethod();
		//testController.calc(3, 5);
		//testController.minus(3, 5, 7);
		//testController.anotherMethod();

		/*testController.setName("TEST");

		SingletonService singletonService = context.getBean("singletonService", SingletonService.class);

		Thread.sleep(1000L);

		SingletonService singletonService1 = context.getBean("singletonService", SingletonService.class);

		PrototypeService prototypeService = context.getBean("prototypeService", PrototypeService.class);

		Thread.sleep(1000L);

		PrototypeService prototypeService1 = context.getBean("prototypeService", PrototypeService.class);

		TestController testController1 = context.getBean("testController", TestController.class);

		log.info("123" + testController1.getName());*/

	}

}
