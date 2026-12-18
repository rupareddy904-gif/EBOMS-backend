
package com.example.demo.service;

import com.example.demo.dto.UserLoginDto;
import com.example.demo.dto.UserRegisterDto;
import com.example.demo.entity.User;

public interface UserService {

    User registerUser(UserRegisterDto dto);

    User loginUser(UserLoginDto dto);
}
