package kh.edu.istad.springrestapi.dto;

public record UserUpdateRequest(
        String username,
        String email,
        Boolean isActive
) {
}