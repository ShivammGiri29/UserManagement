package in.um.main.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.um.main.Mapper.UserMapper;
import in.um.main.dto.UserCreateUpdateDto;
import in.um.main.dto.UserResponseDto;
import in.um.main.entities.User;
import in.um.main.exceptions.UserNotFoundException;
import in.um.main.repository.UserRepository;

@Service
public class UserServiceIMPL implements UserService
{
    private UserRepository userrepository;
    
    @Autowired
	public UserServiceIMPL(UserRepository userrepository) {
		super();
		this.userrepository = userrepository;
	}

	@Override
	public UserResponseDto addUser(UserCreateUpdateDto dto) {
      User user =UserMapper.toEntity(dto);
      User savedUser=userrepository.save(user);
      return UserMapper.toResponseDto(savedUser);
	}

	@Override
    public List<UserResponseDto> getAllUser() {

        return userrepository.findAll()
                .stream()
                .map(UserMapper::toResponseDto)
                .collect(Collectors.toList());
    }
	@Override
	public UserResponseDto getUserById(int id) {

        User user = userrepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        return UserMapper.toResponseDto(user);
    }

	@Override
    public UserResponseDto updateUserById(int id, UserCreateUpdateDto dto) {

        User existingUser = userrepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        UserMapper.updateEntity(existingUser, dto);

        User updatedUser = userrepository.save(existingUser);

        return UserMapper.toResponseDto(updatedUser);
    }


	@Override
    public UserResponseDto deleteUserById(int id) {

        User user = userrepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));

        userrepository.delete(user);

        return UserMapper.toResponseDto(user);
    }
	

}
