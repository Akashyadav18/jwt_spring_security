package com.JwtSpringSecurity.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @PostMapping("/addroom")
    @PreAuthorize("hasRole('ADMIN')")
    public String addRooms(){
        return "Rooms Added Successfully";
    }

    @GetMapping("/getroom/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'GUEST')")
    public String getRoomById(@PathVariable Long id){
        return "Room by id";
    }

    @GetMapping("/Allrooms")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String getRoom(){
        return "All Rooms";
    }
}
