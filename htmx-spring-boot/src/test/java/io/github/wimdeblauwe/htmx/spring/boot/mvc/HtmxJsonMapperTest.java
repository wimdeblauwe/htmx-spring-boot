package io.github.wimdeblauwe.htmx.spring.boot.mvc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(HtmxJsonMapperTest.TestController.class)
@ContextConfiguration(classes = HtmxJsonMapperTest.TestController.class)
@TestPropertySource(properties = "spring.jackson.property-naming-strategy=SNAKE_CASE")
@WithMockUser
class HtmxJsonMapperTest {
    @Autowired private MockMvc mockMvc;
    @Test
    void springJacksonPropertiesApply() throws Exception {
        mockMvc.perform(get("/example"))
               .andExpect(jsonPath("$.first_name").value("Ada"))
               .andExpect(jsonPath("$.firstName").doesNotExist());
    }
    @RestController
    static class TestController {
        @GetMapping("/example")
        Example example() {
            return new Example("Ada");
        }
    }
    record Example(String firstName) {}
}
