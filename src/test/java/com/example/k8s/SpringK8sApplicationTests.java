package com.example.k8s;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc class SpringK8sApplicationTests { @Autowired MockMvc mvc; @Test void endpointsOk() throws Exception { mvc.perform(get("/owners")).andExpect(status().isOk()); mvc.perform(get("/actuator/health")).andExpect(status().isOk()); } }
