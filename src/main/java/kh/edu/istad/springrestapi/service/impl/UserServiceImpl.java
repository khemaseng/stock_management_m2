package kh.edu.istad.springrestapi.service.impl;

import kh.edu.istad.springrestapi.dto.UserCreateRequest;
import kh.edu.istad.springrestapi.dto.UserResponse;
import kh.edu.istad.springrestapi.dto.UserUpdateRequest;
import kh.edu.istad.springrestapi.mapper.UserMapper;
import kh.edu.istad.springrestapi.model.User;
import kh.edu.istad.springrestapi.repository.UserRepository;
import kh.edu.istad.springrestapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    private UserResponse toUserResponse(User user) {
        return user == null ? null : userMapper.mapUserToUserResponse(user);
    }

    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        if (userUpdateRequest == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }

        User updateUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (userUpdateRequest.username() != null && !userUpdateRequest.username().isBlank()) {
            updateUser.setUsername(userUpdateRequest.username().trim());
        }
        if (userUpdateRequest.email() != null && !userUpdateRequest.email().isBlank()) {
            updateUser.setEmail(userUpdateRequest.email().trim());
        }
        if (userUpdateRequest.isActive() != null) {
            updateUser.setIsActive(userUpdateRequest.isActive());
        }

        User updatedUser = userRepository.save(updateUser);
        return userMapper.mapUserToUserResponse(updatedUser);
    }

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        if (userCreateRequest == null || userCreateRequest.username() == null || userCreateRequest.username().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username is required");
        }
        String cleanUsername = userCreateRequest.username().trim();

        if (userRepository.checkUsername(cleanUsername)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        if (userCreateRequest.password() == null || userCreateRequest.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password is required");
        }

        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setUsername(cleanUsername);
        user.setIsActive(true);
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            user.setEmail(cleanUsername + "@example.com");
        }

        User savedUser = userRepository.save(user);
        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    @Override
    public void deleteById(UUID id) {
        User deleteUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
        userRepository.delete(deleteUser);
    }
}