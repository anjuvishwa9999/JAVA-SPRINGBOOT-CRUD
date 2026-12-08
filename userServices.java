package userServices;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import entity.user;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import userRepository.userRepo;

@Service
@Getter
@Setter
@NoArgsConstructor
public class userServices {

    private userRepo userRepo;
    public userServices(userRepo userRepo){
        this.userRepo=userRepo;
    }

    public user createUser(user user){
        user addeduser=userRepo.save(user);
        return addeduser;

    }

    public user getUser(Long id){
        Optional<user> getOneUser = userRepo.findById(id);
        
      if(getOneUser.isPresent()){
        return getOneUser.get();
      }
      return null;
}

public List<user> getAllUser(user user){
    List<user> getAll = userRepo.findAll();

    if( getAll == null){
        return null;

    }
    return getAll;
}
public user updateUser(Long id, user user){
    Optional<user> updatedUser = userRepo.findById(id);
    if(updatedUser.isEmpty()){
        return null;
    }
    user existingUser = updatedUser.get();
    existingUser.setName(user.getName());
    existingUser.setEmail(user.getEmail());
    existingUser.setFeedback(user.getFeedback());
    existingUser.setDate(user.getDate());
    user update= userRepo.save(existingUser);
    return update;
}
public Boolean  deleteUser(Long id){
    Optional<user> deletedUser = userRepo.findById(id);
    if(deletedUser.isPresent()){
        userRepo.deleteById(id);
        return true;
    }
   return false;
    
}

}
