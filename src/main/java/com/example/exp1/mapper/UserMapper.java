package com.example.exp1.mapper;

import com.example.exp1.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/** MyBatis mapper: SQL is written with annotations, so no XML file is needed. */
public interface UserMapper {

    @Insert("INSERT INTO `user` (username, email, age) VALUES (#{username}, #{email}, #{age})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Select("SELECT id, username, email, age, create_time FROM `user` WHERE id = #{id}")
    User selectById(Long id);

    @Select("SELECT id, username, email, age, create_time FROM `user` ORDER BY id")
    List<User> selectAll();

    @Update("UPDATE `user` SET username = #{username}, email = #{email}, age = #{age} WHERE id = #{id}")
    int update(User user);

    @Delete("DELETE FROM `user` WHERE id = #{id}")
    int deleteById(Long id);

    // AI-assisted
    @Select("SELECT COUNT(*) FROM `user`")
    long count();

    // AI-assisted
    @Select("SELECT id, username, email, age, create_time FROM `user` "
            + "WHERE username LIKE CONCAT('%', #{keyword}, '%') ORDER BY id")
    List<User> searchByUsername(@Param("keyword") String keyword);
}
