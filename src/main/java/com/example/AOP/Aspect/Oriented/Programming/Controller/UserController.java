package com.example.AOP.Aspect.Oriented.Programming.Controller;

import com.example.AOP.Aspect.Oriented.Programming.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/create")
    public String create(@RequestParam String name) {
        return userService.createUser(name);
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Long id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/update")
    public String update(@RequestParam Long id,
                         @RequestParam String name) {
        return userService.updateUser(id, name);
    }
}
