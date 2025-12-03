package com.example.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.backend.entity.Post;
import com.example.backend.entity.PostCategory;

public interface PostRepository extends JpaRepository<Post, Long> {
  // 카테고리별 페이징 조회
    Page<Post> findByCategory(PostCategory category, Pageable pageable);

    // 검색까지 나중에: title 포함 검색 등
    Page<Post> findByCategoryAndTitleContaining(PostCategory category, String keyword, Pageable pageable);

}
