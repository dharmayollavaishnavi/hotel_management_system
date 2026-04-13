package com.examples.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examples.entity.MenuEntity;

public interface MenuRepository extends JpaRepository<MenuEntity, Long> {
}