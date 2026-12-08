package userRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import entity.user;

@Repository
@Component
public interface userRepo extends JpaRepository<user,Long> {

}
