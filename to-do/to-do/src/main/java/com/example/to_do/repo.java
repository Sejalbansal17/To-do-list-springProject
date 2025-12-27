package com.example.to_do;


import org.springframework.data.jpa.repository.JpaRepository;

public interface repo extends JpaRepository<todo,Long> {
}
