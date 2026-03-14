package com.gautam.auth_app.dtos;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Data
@Getter
@Setter
@Builder
public class RoleDto {
    private UUID id;
    private String name;
}
