package com.streamvibe.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "content_languages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContentLanguage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id", nullable = false)
    private Content content;

    @Column(name = "language_name", nullable = false)
    private String languageName;
}
