package com.example.MediNest.mapper;

import com.example.MediNest.entity.Role;
import com.example.MediNest.model.RoleModel;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-09T14:42:36-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.1 (Oracle Corporation)"
)
@Component
public class RoleMapperImpl implements RoleMapper {

    @Override
    public RoleModel roleToRoleModel(Role role) {
        if ( role == null ) {
            return null;
        }

        String roleId = null;
        String roleName = null;

        roleId = role.getRoleId();
        roleName = role.getRoleName();

        RoleModel roleModel = new RoleModel( roleId, roleName );

        return roleModel;
    }
}
