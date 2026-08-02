package com.streamvibe.repository;

import com.streamvibe.entity.ContentLanguage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentLanguageRepository extends JpaRepository<ContentLanguage, Long> {

    List<ContentLanguage> findByContentId(Long contentId);
}
