package com.example.backend.dto;

import java.time.LocalDateTime;

import com.example.backend.entity.Post;
import com.example.backend.entity.PostCategory;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostResponse {
    private Long id;
    private PostCategory category;
    private String title;
    private String content;
    private String answer;
    private String author;
    private int hit;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static PostResponse fromEntity(Post post) {
        PostResponse dto = new PostResponse();
        dto.setId(post.getId());
        dto.setCategory(post.getCategory());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setAnswer(post.getAnswer());
        dto.setAuthor(post.getAuthor());
        dto.setHit(post.getHit());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setUpdatedAt(post.getUpdatedAt());
        return dto;
    }
}
