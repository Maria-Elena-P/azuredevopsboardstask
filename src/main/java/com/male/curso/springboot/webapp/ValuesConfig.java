package com.male.curso.springboot.webapp;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

//clase creada para tener las propias confuguraciones, del archivo values.properties
@Configuration
@PropertySources({
	@PropertySource(value="classpath:values.properties", encoding = "UTF-8")
})
public class ValuesConfig {

}
