package com.brainstrommer.ecom_app.service;

import com.brainstrommer.ecom_app.dto.AddressDTO;
import com.brainstrommer.ecom_app.dto.UserRequest;
import com.brainstrommer.ecom_app.dto.UserResponse;
import com.brainstrommer.ecom_app.model.Address;
import com.brainstrommer.ecom_app.model.User;
import com.brainstrommer.ecom_app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service()
@Scope("prototype")
public class UserService {

    @Autowired
    private UserRepository userRepository;
    //List<User> users = new ArrayList();
    public Long id =1L;

    public List<UserResponse> getUsers() {
        return userRepository.findAll().stream()
                .map(this :: mapToUserResponse).collect(Collectors.toList());
    }



    public UserResponse createUser(UserRequest userRequest) {
        User user = mapToUser(userRequest);
        userRepository.save(user);
        return mapToUserResponse(user);
    }

    public Optional<UserResponse> getUserById(Long id) {
        return userRepository.findById(id).map(this::mapToUserResponse);
    }

    public Optional<UserResponse> updateUser(Long id, UserRequest requestUser) {
        return userRepository.findById(id).map(existingUser -> {
            updateUserFromRequest(existingUser,requestUser);
            userRepository.save(existingUser);
            return mapToUserResponse(existingUser);
        });
    }

    private void updateUserFromRequest(User existingUser, UserRequest requestuser) {
        existingUser.setFirstName(requestuser.getFirstName());
        existingUser.setLastName(requestuser.getLastName());
        existingUser.setPhone(requestuser.getPhone());
        existingUser.setEmail(requestuser.getEmail());
        if(requestuser.getAddress() != null) {
            Address address = new Address();
            address.setStreet(requestuser.getAddress().getStreet());
            address.setCity(requestuser.getAddress().getCity());
            address.setState(requestuser.getAddress().getState());
            address.setCountry(requestuser.getAddress().getCountry());
            address.setZipcode(requestuser.getAddress().getZipcode());

            existingUser.setAddress(address);
        }
    }

    private User mapToUser(UserRequest userRequest) {
        User user = new User();
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setPhone(userRequest.getPhone());
        user.setEmail(userRequest.getEmail());
        if(userRequest.getAddress() != null) {
            Address userAddress = new Address();
            userAddress.setCity(userRequest.getAddress().getCity());
            userAddress.setStreet(userRequest.getAddress().getStreet());
            userAddress.setState(userRequest.getAddress().getState());
            userAddress.setCountry(userRequest.getAddress().getCountry());
            userAddress.setZipcode(userRequest.getAddress().getZipcode());

            user.setAddress(userAddress);
        }

        return user;

    }

    private UserResponse mapToUserResponse(User user) {
        UserResponse userResponse = new UserResponse();
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setPhone(user.getPhone());
        userResponse.setEmail(user.getEmail());
        userResponse.setId(user.getId());
        userResponse.setRole(user.getRole());

        if(user.getAddress() != null) {
            AddressDTO userAddress = new AddressDTO();
            userAddress.setCity(user.getAddress().getCity());
            userAddress.setStreet(user.getAddress().getStreet());
            userAddress.setState(user.getAddress().getState());
            userAddress.setCountry(user.getAddress().getCountry());
            userAddress.setZipcode(user.getAddress().getZipcode());

            userResponse.setAddress(userAddress);
        }

        return userResponse;

    }

}
