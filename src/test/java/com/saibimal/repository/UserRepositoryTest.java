package com.saibimal.repository;

import com.saibimal.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findByEmail_shouldReturnUser() {
        User user = User.builder()
                .name("Bob")
                .email("bob@example.com")
                .password("pass")
                .build();
        userRepository.save(user);

        assertThat(userRepository.findByEmail("bob@example.com")).isPresent();
    }

    @Test
    void existsByEmail_shouldReturnTrue() {
        User user = User.builder()
                .name("Carol")
                .email("carol@example.com")
                .password("pass")
                .build();
        userRepository.save(user);

        assertThat(userRepository.existsByEmail("carol@example.com")).isTrue();
        assertThat(userRepository.existsByEmail("ghost@example.com")).isFalse();
    }

    @Test
    void searchByName_shouldReturnMatches() {
        userRepository.save(User.builder().name("Dave Smith").email("dave@example.com").password("p").build());
        userRepository.save(User.builder().name("David Jones").email("david@example.com").password("p").build());
        userRepository.save(User.builder().name("Eve").email("eve@example.com").password("p").build());

        List<User> results = userRepository.searchByName("dav");

        assertThat(results).hasSize(2);
    }
}
