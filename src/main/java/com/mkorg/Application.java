package com.mkorg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
			ConfigurableApplicationContext ctxt = 
					SpringApplication.run(Application.class, args);
		
		//ErailClient clientBean = ctxt.getBean(ErailClient.class);
		//clientBean.invokeRestApi();
	//	ctxt.close();
		
		}

}
