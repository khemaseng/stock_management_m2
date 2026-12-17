package kh.edu.istad.springrestapi.service;

import kh.edu.istad.springrestapi.dto.UserCreateRequest;
import kh.edu.istad.springrestapi.dto.UserResponse;
import kh.edu.istad.springrestapi.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse> getAll();

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    UserResponse getById(UUID id);

    void deleteById(UUID id);
}