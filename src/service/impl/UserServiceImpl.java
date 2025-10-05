package service.impl;
import models.Users;
import service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {

    @Override
    public void deleteUser(List<Users> users, int id) {
        boolean userExists = false;
        for(Users u : users){
            if(id == u.getId()){
                users.remove(u);
                 userExists = true;
                System.out.println("User successfully delete");
            }
        }
        if(!userExists){
            System.out.println("User not found");
        }
    }
}
