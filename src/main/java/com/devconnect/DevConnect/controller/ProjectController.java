package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.project.ProjectDtos.*;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
 private final ProjectService service;
 public ProjectController(ProjectService service){this.service=service;}
 @GetMapping public ResponseEntity<List<Response>> getAllProjects(){return ResponseEntity.ok(service.getAllProjects());}
 @GetMapping("/{projectId}") public ResponseEntity<Response> getProjectById(@PathVariable Long projectId){return ResponseEntity.ok(service.getProjectById(projectId));}
 @GetMapping("/search") public ResponseEntity<List<Response>> getProjectBySkill(@RequestParam String skill){return ResponseEntity.ok(service.getProjectBySkill(skill));}
 @GetMapping("/developer/{developerId}") public ResponseEntity<List<Response>> getProjectByDeveloperId(@PathVariable Long developerId){return ResponseEntity.ok(service.getProjectByDeveloperId(developerId));}
 @PostMapping public ResponseEntity<Response> createProject(@RequestBody CreateRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(request));}
 @PutMapping("/{projectId}") public ResponseEntity<Response> replaceProject(@PathVariable Long projectId,@RequestBody UpdateRequest request){return ResponseEntity.ok(service.replaceProject(projectId,request));}
 @PatchMapping("/{projectId}") public ResponseEntity<Response> updateProject(@PathVariable Long projectId,@RequestBody PatchRequest request){return ResponseEntity.ok(service.updateProject(projectId,request));}
}