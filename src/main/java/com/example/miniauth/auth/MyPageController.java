package com.example.miniauth.auth;

import com.example.miniauth.dto.UserResponse;
import com.example.miniauth.service.UserService;
import java.security.Principal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MyPageController {

    private final UserService userService;

    public MyPageController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/mypage")
    public UserResponse myPage(Principal principal) {
        return userService.findMyPage(principal.getName());
    }
}
