package com.kshrd.service;


import com.kshrd.dto.RoleDto;

import java.util.List;

public interface RoleService {

    void create(RoleDto roleDto);

    List<RoleDto> getAll();

    RoleDto getByName(String roleName);
}
