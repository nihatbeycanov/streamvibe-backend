package com.streamvibe.repository;

import com.streamvibe.entity.ContentGenre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentGenreRepository extends JpaRepository<ContentGenre, Long> {

    List<ContentGenre> findByContentId(Long contentId);
}
