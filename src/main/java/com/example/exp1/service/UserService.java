package com.example.exp1.service;

import com.example.exp1.entity.User;
import com.example.exp1.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/** Business layer: sits between the controller and the mapper. */
@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public User create(User user) {
        userMapper.insert(user);
        // insert() fills user.id via useGeneratedKeys; reload to get create_time too
        return userMapper.selectById(user.getId());
    }

    public User getById(Long id) {
        return userMapper.selectById(id);
    }

    public List<User> list() {
        return userMapper.selectAll();
    }

    /** @return the updated user, or null if the id does not exist */
    public User update(Long id, User user) {
        user.setId(id);
        if (userMapper.update(user) == 0) {
            return null;
        }
        return userMapper.selectById(id);
    }

    /** @return true if a row was deleted */
    public boolean delete(Long id) {
        return userMapper.deleteById(id) > 0;
    }

    // AI-assisted
    /** Total number of users. */
    public long count() {
        return userMapper.count();
    }

    // AI-assisted
    /** Users whose username contains the keyword; a blank keyword returns every user. */
    public List<User> searchByUsername(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return list();
        }
        return userMapper.searchByUsername(keyword.trim());
    }
}
