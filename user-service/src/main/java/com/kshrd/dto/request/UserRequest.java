package com.kshrd.dto.request;

import com.kshrd.model.User;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {
    private String name;
    private String email;

    public User toEntity() {
        return User.builder()
                .email(this.email)
                .name(this.name)
                .build();
    }
}
