package com.astrocheck.PanweAstro;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AstroViewController {

    // ဝင်ဝင်ချင်း http://localhost:8080/ မှာ home.html (Intro Page) ကို ပြပေးမယ်
    @GetMapping("/")
    public String showHomePage() {
        return "forward:/home.html";
    }

    // Explore နှိပ်လိုက်လို့ http://localhost:8080/explore သွားရင် index.html (Dashboard) ကို ပြပေးမယ်
    @GetMapping("/explore")
    public String showDashboardPage() {
        return "forward:/index.html";
    }
}