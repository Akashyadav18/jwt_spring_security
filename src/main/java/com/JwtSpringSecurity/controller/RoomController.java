package com.JwtSpringSecurity.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @PostMapping("/addroom")
    @PreAuthorize("hasAuthority('ROOM_ADD')")
    public String addRooms(){
        return "Rooms Added Successfully";
    }

    @GetMapping("/getroom/{id}")
    @PreAuthorize("hasAuthority('ROOM_VIEW')")
    public String getRoomById(@PathVariable Long id){
        return "Room by id: "+id;
    }

    @GetMapping("/Allrooms")
    @PreAuthorize("hasAuthority('ROOM_VIEW_ALL')")
    public String getRoom(){
        return "All Rooms";
    }
}
