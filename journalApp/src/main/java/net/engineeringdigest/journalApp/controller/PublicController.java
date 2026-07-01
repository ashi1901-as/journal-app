package net.engineeringdigest.journalApp.controller;


import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user){
        System.out.println("Controller Hit");
        System.out.println(user.getUsername());

        userService.saveNewUser(user);

        System.out.println("Saved");
    }


    @GetMapping("/health-check")
    public String healthcheck(){
        return "Ok";
    }
}
