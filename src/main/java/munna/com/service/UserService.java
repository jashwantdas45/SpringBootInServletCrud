package munna.com.service;

import munna.com.Modal.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService
{
    private Map<Integer, User> userDB;

    public UserService(){
        userDB = new HashMap<Integer, User>();
    }
    public User createUser(User userReq)
    {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }
    public List<User> getAllUser()
    {
      return (List<User>) userDB.values();
    }
    public  User getUserById(Integer id)
    {
     return userDB.getOrDefault(id, null);
    }
}
