package com.depgest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import com.depgest.service.IService;






@SpringBootApplication
public class ProjetdpenseApplication implements CommandLineRunner {

	@Autowired
	IService service;
	public static void main(String[] args) {
		SpringApplication.run(ProjetdpenseApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

}}
