package com.supnum.td1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supnum.td1.entity.Server;

public interface ServerRepository extends JpaRepository<Server, Long> {
}
