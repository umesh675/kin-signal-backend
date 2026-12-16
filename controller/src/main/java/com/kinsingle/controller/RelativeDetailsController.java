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
@RequestMapping("/v1/relatives")
public class RelativeDetailsController {

    @Autowired
    private RelativeDetailsService relativeDetailsService;

    @PostMapping("{userId}")
    public ResponseEntity<String> addRelatives(@PathVariable("userId") int userId,
                                               @Valid @RequestBody RelativeDetailModel relativeDetailModel){
        relativeDetailsService.addRelative(userId,relativeDetailModel);

        return ResponseEntity.status(HttpStatus.CREATED).body("Relative Added");
    }

    @GetMapping("{userId}")
    public ResponseEntity<List<RelativeDetailModel>> relatives(@PathVariable("userId") int userId){
        return ResponseEntity.status(HttpStatus.OK).body(relativeDetailsService.getRelatives(userId));
    }
}
