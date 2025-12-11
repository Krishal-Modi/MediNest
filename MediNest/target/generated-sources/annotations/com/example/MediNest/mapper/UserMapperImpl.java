package com.example.MediNest.mapper;

import com.example.MediNest.entity.User;
import com.example.MediNest.model.UserModel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-09T14:42:36-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.1 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User userModelToUser(UserModel usersModel) {
        if ( usersModel == null ) {
            return null;
        }

        User user = new User();

        user.setFirstName( usersModel.getFirstName() );
        user.setLastName( usersModel.getLastName() );
        user.setUsername( usersModel.getUsername() );
        user.setEmail( usersModel.getEmail() );
        user.setPassword( usersModel.getPassword() );
        if ( usersModel.getDateOfBirth() != null ) {
            user.setDateOfBirth( LocalDate.parse( usersModel.getDateOfBirth() ) );
        }
        user.setPhoneNumber( usersModel.getPhoneNumber() );
        user.setGender( usersModel.getGender() );
        user.setAddress( usersModel.getAddress() );

        return user;
    }

    @Override
    public UserModel userToUserModel(User users) {
        if ( users == null ) {
            return null;
        }

        UserModel userModel = new UserModel();

        userModel.setFirstName( users.getFirstName() );
        userModel.setLastName( users.getLastName() );
        userModel.setUsername( users.getUsername() );
        userModel.setEmail( users.getEmail() );
        userModel.setPassword( users.getPassword() );
        if ( users.getDateOfBirth() != null ) {
            userModel.setDateOfBirth( DateTimeFormatter.ISO_LOCAL_DATE.format( users.getDateOfBirth() ) );
        }
        userModel.setPhoneNumber( users.getPhoneNumber() );
        userModel.setGender( users.getGender() );
        userModel.setAddress( users.getAddress() );

        return userModel;
    }

    @Override
    public User updateUsersModel(UserModel usersModel, User users) {
        if ( usersModel == null ) {
            return users;
        }

        users.setFirstName( usersModel.getFirstName() );
        users.setLastName( usersModel.getLastName() );
        users.setUsername( usersModel.getUsername() );
        users.setEmail( usersModel.getEmail() );
        users.setPassword( usersModel.getPassword() );
        if ( usersModel.getDateOfBirth() != null ) {
            users.setDateOfBirth( LocalDate.parse( usersModel.getDateOfBirth() ) );
        }
        else {
            users.setDateOfBirth( null );
        }
        users.setPhoneNumber( usersModel.getPhoneNumber() );
        users.setGender( usersModel.getGender() );
        users.setAddress( usersModel.getAddress() );

        return users;
    }
}
