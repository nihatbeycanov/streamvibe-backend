package com.streamvibe.repository;

import com.streamvibe.entity.Season;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeasonRepository extends JpaRepository<Season, Long> {

    List<Season> findByContentIdOrderBySeasonNumberAsc(Long contentId);
}
