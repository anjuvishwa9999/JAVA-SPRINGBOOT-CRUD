package userController;

import java.util.List;


import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entity.user;
import userServices.userServices;

@RestController
@RequestMapping("/api/user")
public class userController {

    private userServices userServices;

    public userController(userServices userServices){
        this.userServices=userServices;
    }

    @PostMapping
    public ResponseEntity<user> craeteUser(@RequestBody user user){
       user userAdd= userServices.createUser(user);
       return ResponseEntity.status(HttpStatus.CREATED).body(userAdd);
    }

    @GetMapping("/{id}")
    public ResponseEntity<user> getOneUser(@PathVariable Long id){
       user getUser= userServices.getUser(id);
       
       return ResponseEntity.status(HttpStatus.OK).body(getUser);
    }

    @GetMapping
    public ResponseEntity<List<user>> getAllUser(@RequestBody user user){
        List<user> allUser = userServices.getAllUser(user);

        return ResponseEntity.status(HttpStatus.OK).body(allUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<user> updateUser(@PathVariable Long id, @RequestBody user user){
       user updatedUser= userServices.updateUser(id,user);
        return ResponseEntity.status(HttpStatus.OK).body(updatedUser);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteUser(@PathVariable Long id){
        Boolean deletedUser=userServices.deleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedUser);
    }

}
