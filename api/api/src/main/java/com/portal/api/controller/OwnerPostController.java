package com.portal.api.controller;

import com.portal.api.dto.OwnerPostDto;
import com.portal.api.service.OwnerPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/owner")
public class OwnerPostController {
    @Autowired
    private OwnerPostService ownerPostService;

    @PostMapping
    public ResponseEntity createOwnerPost(OwnerPostDto ownerPostDto) {
        ownerPostService.createOwnerCar(ownerPostDto);
        return ResponseEntity.ok().build();
    }

}
