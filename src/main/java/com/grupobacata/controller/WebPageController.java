package com.grupobacata.dianautomation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class WebPageController {

    @GetMapping("/")
    public RedirectView redirectToIndex() {
        return new RedirectView("index.html");
    }
}