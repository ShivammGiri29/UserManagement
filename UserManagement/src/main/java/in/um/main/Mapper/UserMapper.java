package in.um.main.Mapper;

import in.um.main.dto.UserCreateUpdateDto;
import in.um.main.dto.UserResponseDto;
import in.um.main.entities.User;

public class UserMapper
{
	public static  UserResponseDto toResponseDto(User user)
	
	{
		return new UserResponseDto(
				user.getId(),
				user.getName(),
				user.getEmail(),
				user.getPhoneno()
				);
	}
	  public static User toEntity(UserCreateUpdateDto dto) {
	        User user = new User();
	        user.setName(dto.getName());
	        user.setEmail(dto.getEmail());
	        user.setPassword(dto.getPassword());
	        user.setPhoneno(dto.getPhone());
	        return user;
	    }
	  public static void updateEntity(User existing, UserCreateUpdateDto dto) {
	        existing.setName(dto.getName());
	        existing.setEmail(dto.getEmail());
	        existing.setPassword(dto.getPassword());
	        existing.setPhoneno(dto.getPhone());
	    }


}
