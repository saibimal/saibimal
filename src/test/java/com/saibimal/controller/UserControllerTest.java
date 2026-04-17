package com.saibimal.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saibimal.dto.UserDTO;
import com.saibimal.model.User;
import com.saibimal.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    private UserDTO sampleDTO() {
        return UserDTO.builder()
                .id(1L)
                .name("Alice")
                .email("alice@example.com")
                .role(User.Role.USER)
                .build();
    }

    @Test
    void getAll_shouldReturn200() throws Exception {
        when(userService.findAll()).thenReturn(List.of(sampleDTO()));

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("alice@example.com"));
    }

    @Test
    void getById_shouldReturn200() throws Exception {
        when(userService.findById(1L)).thenReturn(sampleDTO());

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice"));
    }

    @Test
    void create_shouldReturn201() throws Exception {
        UserDTO req = UserDTO.builder()
                .name("Alice")
                .email("alice@example.com")
                .password("secret")
                .build();

        when(userService.create(any(UserDTO.class))).thenReturn(sampleDTO());

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_shouldReturn204() throws Exception {
        doNothing().when(userService).delete(1L);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());
    }
}
