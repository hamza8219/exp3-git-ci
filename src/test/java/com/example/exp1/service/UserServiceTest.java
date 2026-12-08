package com.example.exp1.service;

import com.example.exp1.entity.User;
import com.example.exp1.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

// AI-assisted: test skeleton drafted with AI, reviewed and understood by me
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void getById_returnsUser() {
        User u = new User();
        u.setId(1L);
        u.setUsername("alice");
        when(userMapper.selectById(1L)).thenReturn(u);

        assertEquals("alice", userService.getById(1L).getUsername());
    }

    @Test
    void update_returnsNullWhenIdMissing() {
        User u = new User();
        when(userMapper.update(u)).thenReturn(0);

        assertNull(userService.update(99L, u));
    }

    @Test
    void delete_trueWhenRowDeleted_falseOtherwise() {
        when(userMapper.deleteById(1L)).thenReturn(1);
        when(userMapper.deleteById(2L)).thenReturn(0);

        assertTrue(userService.delete(1L));
        assertFalse(userService.delete(2L));
        verify(userMapper).deleteById(1L);
    }
}
