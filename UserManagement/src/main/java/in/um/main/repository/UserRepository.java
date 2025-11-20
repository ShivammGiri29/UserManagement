package in.um.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.um.main.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>
{

}
