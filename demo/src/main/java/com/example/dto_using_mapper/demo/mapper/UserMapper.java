package com.example.dto_using_mapper.demo.mapper;

import com.example.dto_using_mapper.demo.entity.Contact;
import com.example.dto_using_mapper.demo.entity.User;
import com.example.dto_using_mapper.demo.entity.UserResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")

public interface UserMapper {
    //just the user table
//    @BeanMapping(ignoreByDefault = true)
//    @Mapping(source = "username", target = "name")
//  @Mapping(source = "dateofbirth", target = "dob")
//    @Mapping(target = "password", ignore = true)
//    @Mapping(source = "status", target = "status", defaultValue = "INACTIVE")
//    UserResponse mapUsertoUserResponse (User user);

    //mapping user as well as contact table
    @Mapping(source = "user.id", target = "id")
    @Mapping(source = "user.username", target = "name")
    @Mapping(target = "password", ignore = true)
    @Mapping(source = "user.dateofbirth", target = "dob")
    @Mapping(source = "user.status", target = "status", defaultValue = "INACTIVE")
    @Mapping(source = "contact.mobileNumber", target = "mob", qualifiedByName = "maskPhone")
    @Mapping(source = "contact.email", target = "emailId")
    UserResponse mapUserAndContactToUserResponse(User user, Contact contact);

    @Named("maskPhone")
    static String getPhoneNumber(String phone){
        return "****"+phone.substring(4);
    }
}