package ru.practicum.service.user;

import ru.practicum.service.user.dto.UserDto;

import java.util.List;

public interface UserService {

    List<UserDto> getAllUsers(List<Long> ids, Long from, Long size);

    UserDto saveUser(UserDto userDto);

    void delete(Long userId);

}
