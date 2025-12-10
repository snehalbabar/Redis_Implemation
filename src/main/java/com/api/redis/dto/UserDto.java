package com.api.redis.dto;


import com.api.redis.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserDto {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "USERS";

    //saver User
    public User save(User userDetails){
        redisTemplate.opsForHash().put(KEY, userDetails.getUserId(), userDetails);
        return userDetails;
    }

    public User get(String  userId){
     return(User) redisTemplate.opsForHash().get(KEY, userId);
    }

    //final all

    public Map<Object,Object> FinalAll(){
       return redisTemplate.opsForHash().entries(KEY);
    }

    //delete
    public void delete(String userId){
        redisTemplate.opsForHash().delete(KEY, userId);
    }

    //update

    public User update(User userDetails){
         redisTemplate.opsForHash().put(KEY, userDetails.getUserId(),userDetails);
         return userDetails;
    }






}
