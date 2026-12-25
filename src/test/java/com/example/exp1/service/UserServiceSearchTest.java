package com.example.exp1.service;

import com.example.exp1.entity.User;
import com.example.exp1.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// AI-assisted: test cases drafted with AI, reviewed and understood by me
@ExtendWith(MockitoExtension.class)
class UserServiceSearchTest {

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void search_trimsKeywordAndDelegatesToMapper() {
        User u = new User();
        u.setUsername("alice");
        when(userMapper.searchByUsername("ali")).thenReturn(List.of(u));

        List<User> result = userService.searchByUsername("  ali ");

        assertEquals(1, result.size());
        assertEquals("alice", result.get(0).getUsername());
    }

    @Test
    void search_blankKeywordReturnsAllUsers() {
        when(userMapper.selectAll()).thenReturn(List.of(new User(), new User()));

        assertEquals(2, userService.searchByUsername("   ").size());
        verify(userMapper, never()).searchByUsername(anyString());
    }
}
