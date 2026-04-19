package giuseppetavella.demospringboot.controllers;

import giuseppetavella.demospringboot.payloads.UserToSendDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {

    @GetMapping
    public String home() {
        return "server works!";
    }
    
    @GetMapping("/user")
    public UserToSendDTO userToSend() {
        return new UserToSendDTO("Giuseppe", "Tavella");
    }
    
}
