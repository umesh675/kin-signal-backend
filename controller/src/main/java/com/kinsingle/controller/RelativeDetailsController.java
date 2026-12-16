package com.kinsingle.controller;

import com.kinsingle.model.RelativeDetailModel;
import com.kinsingle.service.RelativeDetailsService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/relative")
public class RelativeDetailsController {

    @Autowired
    private RelativeDetailsService relativeDetailsService;

    @PostMapping("/add/{userId}")
    public ResponseEntity<String> addRelatives(@PathVariable("userId") int userId,
                                               @Valid @RequestBody RelativeDetailModel relativeDetailModel){
        relativeDetailsService.addRelative(userId,relativeDetailModel);

        return ResponseEntity.status(HttpStatus.CREATED).body("Relative Added");
    }

    @GetMapping("/relatives/{userId}")
    public ResponseEntity<List<RelativeDetailModel>> relatives(@PathVariable("userId") int userId){
        System.out.println("Hello hi ----");
        return ResponseEntity.status(HttpStatus.OK).body(relativeDetailsService.getRelatives(userId));
    }
}
