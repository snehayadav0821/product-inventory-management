
package com.inventory.product.integration;

import com.inventory.product.repository.UserRepository;
import com.inventory.product.entity.AppUser;
import com.inventory.product.entity.Role;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import org.springframework.web.context.WebApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;

import com.jayway.jsonpath.JsonPath;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class SecurityIntegrationTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {

        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(springSecurity())
                .build();

        if (!userRepository.existsByUsername("testuser")) {

            userRepository.save(
                    new AppUser(
                            "testuser",
                            passwordEncoder.encode("TestUser@123"),
                            Role.USER
                    )
            );
        }
    }

    private String login(
            String username,
            String password) throws Exception {

        String json = """
                {
                    "username": "%s",
                    "password": "%s"
                }
                """.formatted(username, password);

        String response = mockMvc.perform(

                        post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)

                )
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return JsonPath.read(response, "$.token");
    }

    @Test
    void testRegisterUser() throws Exception {

        String json = """
                {
                    "username": "newuser",
                    "password": "NewUser@123"
                }
                """;

        mockMvc.perform(
                        post("/auth/register")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )
                .andExpect(status().isCreated());
    }

    @Test
    void testWithoutToken() throws Exception {

        mockMvc.perform(get("/products"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testInvalidToken() throws Exception {

        mockMvc.perform(
                        get("/products")
                                .header(
                                        "Authorization",
                                        "Bearer invalid-token"
                                )
                )
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testUserCanViewProducts() throws Exception {

        String token =
                login("testuser", "TestUser@123");

        mockMvc.perform(
                        get("/products")
                                .header(
                                        "Authorization",
                                        "Bearer " + token
                                )
                )
                .andExpect(status().isOk());
    }

    @Test
    void testUserCannotDeleteProduct() throws Exception {

        String token =
                login("testuser", "TestUser@123");

        mockMvc.perform(
                        delete("/products/1")
                                .header(
                                        "Authorization",
                                        "Bearer " + token
                                )
                )
                .andExpect(status().isForbidden());
    }

    @Test
    void testAdminCanCreateProduct() throws Exception {

        String token =
                login("admin", "TestAdmin@12345");

        String json = """
                {
                    "name": "Webcam",
                    "quantity": 10,
                    "price": 85.0,
                    "category": "Electronics"
                }
                """;

        mockMvc.perform(
                        post("/products")
                                .header(
                                        "Authorization",
                                        "Bearer " + token
                                )
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$.name").value("Webcam")
                );
    }

    @Test
    void testIncorrectPassword() throws Exception {

        String json = """
                {
                    "username": "testuser",
                    "password": "wrongpassword"
                }
                """;

        mockMvc.perform(
                        post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )
                .andExpect(status().isUnauthorized());
    }
}
