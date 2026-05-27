package com.payflow.payflow_api.service;

import com.payflow.payflow_api.DTO.CreateUserDto;
import com.payflow.payflow_api.entity.User;
import com.payflow.payflow_api.exception.UserExpection;
import com.payflow.payflow_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsersService {

    @Autowired
    private UserRepository userRepository;


    public User createUser(CreateUserDto userDto) throws UserExpection {
       System.out.println(userDto);

        User user = new User();
        user.setName(userDto.getName());
        user.setPhone_number(userDto.getPhone_number());
        String phone = userDto.getPhone_number();
        String last4 = phone.substring(phone.length() - 4);
        String cleanName = userDto.getName().replaceAll("\\s+", "").toLowerCase();
        String upiId = cleanName + last4 + "@okaxis";
        user.setUpi_id(upiId);
        user.setBalance(5000.0);
        return userRepository.save(user);
    }



    public List<User> fetchUsersService() throws  UserExpection{
            List<User> users = userRepository.findAll();
            if (users.isEmpty()) {
                throw  new UserExpection("No users");
            }

            return users;
    }

    public User fetchUser(Long id) throws  UserExpection{
        Optional<User> user = userRepository.findById(id);

        if (user.isEmpty()) {
            throw new UserExpection("No user Found");
        }
        return user.get();
    }

}
