package com.klef.fsad.sdp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.sdp.entity.Admin;
import com.klef.fsad.sdp.service.AdminService;

@RestController
@CrossOrigin("*")   // allows any frontend URL
@RequestMapping("adminapi")

public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/")
    public String index() {
        return "Full Stack SDP Project";
    }

    @PostMapping("/verifyadminlogin")
    public ResponseEntity<?> checkadminlogin(@RequestBody Admin admin) {

        try {
            Admin a = adminService.verifyAdminLogin(admin.getUsername(), admin.getPassword());

            if (a != null) {
                return ResponseEntity.status(200).body(a);
            } else {
                return ResponseEntity.status(401).body("Login Invalid");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(500).body("Internal Server Error");
        }
    }
}