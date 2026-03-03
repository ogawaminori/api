package com.example.apispring.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.apispring.domain.User;
import com.example.apispring.dto.UserRequest;
import com.example.apispring.dto.UserResponse;
import com.example.apispring.dto.UserSerachCriteria;
import com.example.apispring.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*", methods = { RequestMethod.GET,
        RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE })
public class UserApiController {

    @Autowired
    private UserService userService;

    // ユーザー一覧取得（GET /users?name=xxx&email=yyy）
    // クエリパラメータ（@RequestParam）の使用例
    @GetMapping("")
    public ResponseEntity<List<UserResponse>> getUsers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email) {
        // 検索条件に基づいてユーザーを取得
        List<User> users = userService.findByNameAndEmail(name, email);
        List<UserResponse> userResponses = new ArrayList<>();
        for (User user : users) {
            userResponses.add(new UserResponse(user));
        }
        return ResponseEntity.ok(userResponses);
    }

    // ユーザー一覧取得（GET /users?name=xxx&email=yyy）
    // クエリパラメータ（@ModelAttribute）の使用例
    @GetMapping("search")
    public ResponseEntity<List<UserResponse>> getUsers(
            @Valid @ModelAttribute UserSerachCriteria searchCriteria) {
        // 検索条件に基づいてユーザーを取得
        List<User> users = userService.findByNameAndEmail(searchCriteria.getName(),
                searchCriteria.getEmail());
        List<UserResponse> userResponses = new ArrayList<>();
        for (User user : users) {
            userResponses.add(new UserResponse(user));
        }
        return ResponseEntity.ok(userResponses);
    }

    // 特定IDのユーザー取得（GET /users/{id}）
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new UserResponse(user));
    }

    // 新規ユーザー作成（POST /users）
    @PostMapping("")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        User user = new User(null, request.getName(), request.getEmail());
        Integer userId = userService.insert(user);
        user.setId(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(new UserResponse(user));
    }

    // ユーザー更新（PUT /users/{id}）
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Integer id, @RequestBody UserRequest request) {
        // 存在確認
        User existingUser = userService.findById(id);
        if (existingUser == null) {
            return ResponseEntity.notFound().build();
        }
        // 更新
        User user = new User(id, request.getName(), request.getEmail());
        userService.update(user);
        return ResponseEntity.ok(new UserResponse(user));
    }

    // ユーザー削除（DELETE /users/{id}）
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        // 存在確認
        User existingUser = userService.findById(id);
        if (existingUser == null) {
            return ResponseEntity.notFound().build();
        }
        // 削除
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
