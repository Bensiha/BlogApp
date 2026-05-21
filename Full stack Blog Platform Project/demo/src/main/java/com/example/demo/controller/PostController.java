package com.example.demo.controller;

import com.example.demo.model.Post;
import com.example.demo.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping("/posts/create")
    public String showCreatePostPage() {
        return "create-post";
    }

    @PostMapping("/posts/create")
    public String createPost(@ModelAttribute Post post, Principal principal) {
        postService.createPost(post, principal.getName());
        return "redirect:/home";
    }
}