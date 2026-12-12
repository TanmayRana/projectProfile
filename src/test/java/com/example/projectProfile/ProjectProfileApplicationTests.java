package com.example.projectProfile;

import com.example.projectProfile.repository.CustomerRepository;
import com.example.projectProfile.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=${TEST_DB_URL:jdbc:h2:mem:projectprofile;MODE=PostgreSQL}",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=${TEST_DB_USERNAME:sa}",
        "spring.datasource.password=${TEST_DB_PASSWORD:}",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect",
        "logging.file.name="
})
@AutoConfigureMockMvc
@ActiveProfiles("prod")
@Transactional
class ProjectProfileApplicationTests {

    private static final String CUSTOMER = """
            {"name":"Audit Customer","email":"audit@example.test"}
            """;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JsonMapper jsonMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void productionAllowsRequestsWithoutAuthentication() throws Exception {
        mvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    void userPasswordsAreHashedAndNeverReturned() throws Exception {
        String request = """
                {"id":999,"username":"audit-user","email":"user@example.test","password":"test-password","role":"USER"}
                """;
        String response = mvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON).content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.password").doesNotExist())
                .andReturn().getResponse().getContentAsString();
        long userId = jsonMapper.readTree(response).path("data").path("id").asLong();
        assertThat(userId).isPositive().isNotEqualTo(999);
        String storedPassword = userRepository.findById(userId).orElseThrow().getPassword();
        assertThat(Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8().matches("test-password", storedPassword))
                .isTrue();

        mvc.perform(get("/api/users/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.password").doesNotExist());
        mvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].password").doesNotExist());
        mvc.perform(put("/api/users/{id}", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request.replace("test-password", "new-test-password")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.password").doesNotExist());
        assertThat(Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8().matches(
                "new-test-password", userRepository.findById(userId).orElseThrow().getPassword())).isTrue();
    }

    @Test
    void reportsValidationConflictsAndMissingResources() throws Exception {
        mvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON).content("""
                                {"name":"Invalid","price":123456789.123,"stockQuantity":-1}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.data.customerId").exists())
                .andExpect(jsonPath("$.data.price").exists())
                .andExpect(jsonPath("$.data.stockQuantity").exists());
        mvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON).content("{"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/customers/123456"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Customer not found"));
        mvc.perform(patch("/api/customers"))
                .andExpect(status().isMethodNotAllowed());
        createCustomer();
        mvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON).content(CUSTOMER))
                .andExpect(status().isConflict());
    }

    @Test
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    void returnsProductCustomerDetailsAndCascadesCustomerDeletion() throws Exception {
        long customerId = createCustomer();
        try {
            String response = mvc.perform(post("/api/products")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("""
                                    {"name":"Audit Product","price":15.99,"customerId":%d}
                                    """.formatted(customerId)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.customerName").value("Audit Customer"))
                    .andExpect(jsonPath("$.data.status").value("AVAILABLE"))
                    .andExpect(jsonPath("$.data.stockQuantity").value(0))
                    .andReturn().getResponse().getContentAsString();
            long productId = jsonMapper.readTree(response).path("data").path("id").asLong();

            mvc.perform(get("/api/products/customer/{id}", customerId))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data[0].customerName").value("Audit Customer"));
            mvc.perform(delete("/api/customers/{id}", customerId))
                    .andExpect(status().isOk());
            mvc.perform(get("/api/products/{id}", productId))
                    .andExpect(status().isNotFound());
        } finally {
            customerRepository.deleteById(customerId);
        }
    }

    private long createCustomer() throws Exception {
        String response = mvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON).content(CUSTOMER))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return jsonMapper.readTree(response).path("data").path("id").asLong();
    }
}
