package com.example.controller;

import com.example.model.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    List<UserProfile> users = new ArrayList<>(Arrays.asList(
            new UserProfile(1L,"john_doe","john@mail.com","John Doe",25,"USA","Developer",true),
            new UserProfile(2L,"alice","alice@mail.com","Alice Smith",30,"UK","Designer",true),
            new UserProfile(3L,"mike","mike@mail.com","Mike Brown",22,"Canada","Student",false)
    ));

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<UserProfile>> all(){
        return new ApiResponse<>(true,"All users",users);
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfile>> byId(@PathVariable Long id){
        return users.stream()
                .filter(u->u.getUserId().equals(id))
                .findFirst()
                .map(u->ResponseEntity.ok(
                        new ApiResponse<>(true,"User found",u)))
                .orElse(ResponseEntity.status(404)
                        .body(new ApiResponse<>(false,"User not found",null)));
    }

    // ✅ CREATE
    @PostMapping
    public ApiResponse<UserProfile> create(@RequestBody UserProfile u){
        u.setUserId((long)(users.size()+1));
        users.add(u);
        return new ApiResponse<>(true,"User created successfully",u);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfile>> update(@PathVariable Long id,
                                                            @RequestBody UserProfile updated){
        for(UserProfile u:users){
            if(u.getUserId().equals(id)){
                u.setUsername(updated.getUsername());
                u.setEmail(updated.getEmail());
                u.setFullName(updated.getFullName());
                u.setAge(updated.getAge());
                u.setCountry(updated.getCountry());
                u.setBio(updated.getBio());

                return ResponseEntity.ok(
                        new ApiResponse<>(true,"User updated",u));
            }
        }
        return ResponseEntity.status(404)
                .body(new ApiResponse<>(false,"User not found",null));
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id){
        boolean removed = users.removeIf(u->u.getUserId().equals(id));
        return removed ?
                new ApiResponse<>(true,"User deleted",null) :
                new ApiResponse<>(false,"User not found",null);
    }

    // ✅ SEARCH BY USERNAME
    @GetMapping("/search")
    public ApiResponse<List<UserProfile>> byUsername(@RequestParam String username){
        List<UserProfile> result = users.stream()
                .filter(u->u.getUsername().toLowerCase()
                        .contains(username.toLowerCase()))
                .toList();

        return new ApiResponse<>(true,"Search results",result);
    }

    // ✅ FILTER BY COUNTRY
    @GetMapping("/country/{country}")
    public ApiResponse<List<UserProfile>> byCountry(@PathVariable String country){
        List<UserProfile> result = users.stream()
                .filter(u->u.getCountry().equalsIgnoreCase(country))
                .toList();

        return new ApiResponse<>(true,"Users from "+country,result);
    }

    // ✅ AGE RANGE
    @GetMapping("/age-range")
    public ApiResponse<List<UserProfile>> byAge(@RequestParam int min,
                                                @RequestParam int max){
        List<UserProfile> result = users.stream()
                .filter(u->u.getAge()>=min && u.getAge()<=max)
                .toList();

        return new ApiResponse<>(true,"Users in age range",result);
    }

    // ✅ ACTIVATE
    @PatchMapping("/{id}/activate")
    public ApiResponse<UserProfile> activate(@PathVariable Long id){
        for(UserProfile u:users){
            if(u.getUserId().equals(id)){
                u.setActive(true);
                return new ApiResponse<>(true,"User activated",u);
            }
        }
        return new ApiResponse<>(false,"User not found",null);
    }

    // ✅ DEACTIVATE
    @PatchMapping("/{id}/deactivate")
    public ApiResponse<UserProfile> deactivate(@PathVariable Long id){
        for(UserProfile u:users){
            if(u.getUserId().equals(id)){
                u.setActive(false);
                return new ApiResponse<>(true,"User deactivated",u);
            }
        }
        return new ApiResponse<>(false,"User not found",null);
    }
}