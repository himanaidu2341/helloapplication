package vignan.example.hello;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
public class HelloController {

    @RequestMapping("/hi")
    public String sayhello() {
        return "Hello, World! from spring boot application";
    }
}
