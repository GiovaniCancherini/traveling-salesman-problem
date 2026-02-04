package com.cancherini.traveling_salesman_problem.config;

import com.formdev.flatlaf.FlatLightLaf;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

import javax.swing.*;

@Configuration
public class UiConfig {

    @PostConstruct
    public void setupLookAndFeel() {
        FlatLightLaf.setup();
        UIManager.put("Button.arc", 12);
        UIManager.put("Component.arc", 12);
    }
}
