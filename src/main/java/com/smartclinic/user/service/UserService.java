
package com.smartclinic.user.service;

import com.smartclinic.user.dto.request.CreateUserRequest;
import com.smartclinic.user.dto.response.UserResponse;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);

}
