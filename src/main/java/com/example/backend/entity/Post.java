package com.example.backend.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 기본 생성자 접근 제한
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PostCategory category;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false) // 대용량 텍스트 저장
    private String content;

    @Column(length = 255) // 대용량 텍스트 저장
    private String answer;

    @Column(nullable = false)
    private String author; // 작성자 (추후 Member 엔티티와 연관관계 매핑 가능)

    //조회수
    private int hit = 0;

    //caeatedAt;
    @CreationTimestamp
    private LocalDateTime createdAt;

    //updateAt;
    @UpdateTimestamp
    private LocalDateTime updateAt;
}