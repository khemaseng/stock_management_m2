package kh.edu.istad.springrestapi.mapper;

import kh.edu.istad.springrestapi.dto.UserCreateRequest;
import kh.edu.istad.springrestapi.dto.UserResponse;
import kh.edu.istad.springrestapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
}