package com.streamvibe.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "content_genres")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContentGenre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id", nullable = false)
    private Content content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genre_id", nullable = false)
    private Genre genre;
}
