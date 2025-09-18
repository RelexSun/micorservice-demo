package com.kshrd.service.implementation;

import com.kshrd.config.KeycloakPropertiesConfig;
import com.kshrd.dto.RoleDto;
import com.kshrd.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RolesResource;
import org.keycloak.representations.idm.RoleRepresentation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final Keycloak keycloak;
    private final KeycloakPropertiesConfig propertiesConfig;

    private RolesResource rolesResourceInstance() {
        return keycloak.realm(propertiesConfig.getRealm()).roles();
    }

    @Override
    public void create(RoleDto roleDto) {
        RoleRepresentation role = new RoleRepresentation();
        role.setName(roleDto.name());
        role.setDescription(roleDto.description());

        rolesResourceInstance().create(role);
    }

    @Override
    public List<RoleDto> getAll() {
        var roleRepresentations = rolesResourceInstance().list();

        return roleRepresentations.stream().map(r -> new RoleDto(r.getName(), r.getDescription())).toList();
    }

    @Override
    public RoleDto getByName(String roleName) {
        var roleRepresentation = rolesResourceInstance().get(roleName).toRepresentation();

        return new RoleDto(roleRepresentation.getName(), roleRepresentation.getDescription());
    }
}
