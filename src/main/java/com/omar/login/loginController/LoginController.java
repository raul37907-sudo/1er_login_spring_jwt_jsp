package com.omar.login.loginController; 

import com.omar.login.serviceLogin.ServiceLogin;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class LoginController {

    private final ServiceLogin serviceLogin;

    public LoginController(ServiceLogin serviceLogin) {
        this.serviceLogin = serviceLogin;
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // JSP en /WEB-INF/jsp/login.jsp
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String mail,
                                @RequestParam String password,
                                Model model) {
        String token = serviceLogin.validarLogin(mail, password);

        if (token != null) {
            model.addAttribute("success", "Login exitoso. Token generado: " + token);
        } else {
            model.addAttribute("error", "Credenciales inválidas");
        }

        return "login";
    }
}


