package com.male.curso.springboot.webapp.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.male.curso.springboot.webapp.models.User;
import com.male.curso.springboot.webapp.models.dto.UserDto;


@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/details")
    public UserDto details() {

        User user = new User("Male", "Paredes");

        UserDto userDto = new UserDto();
        userDto.setUser(user);
        userDto.setTitle("Hola mundo Spring Boot");

        return userDto;
    }

    @GetMapping("/list")
    public List<User> list(){

         User user = new User("Male", "Paredes");
         User user2 = new User("Ana", "Alas");
         User user3 = new User("Lupe", "Oro");

         List<User> users = new ArrayList<>();
         users.add(user);
         users.add(user2);
         users.add(user3);

         //Otra forma de añadir a la lista
         //List<User> users = Arrays.asList(user,user2,user3);

         return users;

    }

    @GetMapping("/details-map")
    public Map<String, Object> detailsMap() {

        User user = new User("Male", "Paredes");
        Map<String, Object> body = new HashMap<>();

        body.put("title", "Hola mundo Spring Boot");
        body.put("user", user);

        return body;
    }

}