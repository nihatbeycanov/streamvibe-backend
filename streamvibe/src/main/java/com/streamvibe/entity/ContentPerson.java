package com.streamvibe.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "content_people")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContentPerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id", nullable = false)
    private Content content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;

    // ACTOR, DIRECTOR, MUSIC
    @Column(nullable = false)
    private String role;

    @Column(name = "character_name")
    private String characterName;
}
