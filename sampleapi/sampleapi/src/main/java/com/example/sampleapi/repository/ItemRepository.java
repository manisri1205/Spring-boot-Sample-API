package com.example.sampleapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sampleapi.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Integer> {
}