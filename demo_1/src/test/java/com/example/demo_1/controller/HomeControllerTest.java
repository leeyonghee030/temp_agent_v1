package com.example.demo_1.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(HomeController.class)
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homeRendersTitleAndScriptInUtf8() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(content().encoding("UTF-8"))
                .andExpect(content().string(containsString("<h1>Three.js 데모</h1>")))
                .andExpect(content().string(containsString("src=\"/js/home.js\"")));
    }

    @Test
    void homeScriptIsServed() throws Exception {
        mockMvc.perform(get("/js/home.js"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("BoxGeometry")));
    }

}
