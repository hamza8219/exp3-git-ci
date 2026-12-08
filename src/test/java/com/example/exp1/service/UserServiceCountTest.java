package com.example.exp1.service;

import com.example.exp1.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

// AI-assisted: test case drafted with AI, reviewed and understood by me
@ExtendWith(MockitoExtension.class)
class UserServiceCountTest {

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void count_returnsValueFromMapper() {
        when(userMapper.count()).thenReturn(7L);

        assertEquals(7L, userService.count());
    }
}
