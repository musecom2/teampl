package com.example.backend.repository.item;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.item.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByBrand(String brand);

    List<Item> findByTitleContaining(String keyword);
}