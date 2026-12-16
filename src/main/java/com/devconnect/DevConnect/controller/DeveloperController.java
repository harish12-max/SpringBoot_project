package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.developer.DeveloperDtos.*;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {
 private final DeveloperService service;
 public DeveloperController(DeveloperService service){this.service=service;}
 @GetMapping public ResponseEntity<List<Response>> getAllDevelopers(){return ResponseEntity.ok(service.getAllDevelopers());}
 @GetMapping("/{id}") public ResponseEntity<Response> getDeveloperById(@PathVariable Long id){return ResponseEntity.ok(service.getDeveloperById(id));}
 @GetMapping("/search") public ResponseEntity<List<Response>> getDevelopersBySkill(@RequestParam String skill){return ResponseEntity.ok(service.getDeveloperBySkill(skill));}
 @PostMapping public ResponseEntity<Response> createDeveloper(@RequestBody CreateRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(service.createDeveloper(request));}
 @PutMapping("/{id}") public ResponseEntity<Response> replaceDeveloper(@PathVariable Long id,@RequestBody UpdateRequest request){return ResponseEntity.ok(service.replaceDeveloper(id,request));}
 @PatchMapping("/{id}") public ResponseEntity<Response> updateDeveloper(@PathVariable Long id,@RequestBody PatchRequest request){return ResponseEntity.ok(service.updateDeveloper(id,request));}
}