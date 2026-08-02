package com.streamvibe.repository;

import com.streamvibe.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentRepository extends JpaRepository<Content, Long> {

    List<Content> findByIsFeaturedTrue();

    List<Content> findByTypeOrderByTopTenRankAsc(String type);

    List<Content> findByTypeAndIsTrendingTrue(String type);

    List<Content> findByTypeAndIsNewReleaseTrue(String type);

    List<Content> findByTypeAndIsMustWatchTrue(String type);

    List<Content> findByType(String type);
}
