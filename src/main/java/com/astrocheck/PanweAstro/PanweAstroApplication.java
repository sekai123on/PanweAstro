package com.astrocheck.PanweAstro;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.TimeZone;

import java.util.TimeZone;

@SpringBootApplication
public class PanweAstroApplication {
	public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Yangon"));
		SpringApplication.run(PanweAstroApplication.class, args);
	}
}
