package com.streamvibe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// used for cast / director / music listing on content detail
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PersonRoleResponse {
    private Long id;
    private String name;
    private String photoUrl;
    private String role;
    private String characterName;
}
