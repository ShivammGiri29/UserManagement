package in.um.main.services;

import java.util.List;

import in.um.main.dto.UserCreateUpdateDto;
import in.um.main.dto.UserResponseDto;
import in.um.main.entities.User;

public interface UserService 
{
	public UserResponseDto addUser(UserCreateUpdateDto dto);
    public List<UserResponseDto> getAllUser() ;
    public UserResponseDto getUserById(int id) ;
    public UserResponseDto updateUserById(int id, UserCreateUpdateDto dto) ;
    public UserResponseDto deleteUserById(int id) ;
	

}
