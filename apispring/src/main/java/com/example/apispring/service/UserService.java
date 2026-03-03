package com.example.apispring.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.apispring.domain.User;

@Service
public class UserService {
    private static List<User> users = new ArrayList<>();
    static {
        users.add(new User(1, "hoge", "your_mail@example.com"));
        users.add(new User(2, "fuga", "your_mail2@example.com"));
        users.add(new User(3, "piyo", "your_mail3@example.com"));
    }

    public List<User> findByNameAndEmail(String name, String email) {
        System.out.println("findByNameAndEmailメソッドが実施されました。name: "
                + name + ", email: " + email);
        return users;
    }

    public User findById(Integer id) {
        System.out.println("findByIdメソッドが実施されました。");
        return users.get(0);
    }

    public Integer insert(User user) {
        System.out.println("insertメソッドが実施されました。");
        return 10;
    }

    public void update(User user) {
        System.out.println("updateメソッドが実施されました。");
        return;
    }

    public void deleteById(Integer id) {
        System.out.println("deleteByIdメソッドが実施されました。");
        return;
    }
}
