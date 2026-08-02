package com.streamvibe.repository;

import com.streamvibe.entity.ContentPerson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContentPersonRepository extends JpaRepository<ContentPerson, Long> {

    List<ContentPerson> findByContentId(Long contentId);

    List<ContentPerson> findByContentIdAndRole(Long contentId, String role);
}
