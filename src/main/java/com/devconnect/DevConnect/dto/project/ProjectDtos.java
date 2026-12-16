package com.devconnect.DevConnect.dto.project;
import java.time.LocalDateTime;
import java.util.List;
public final class ProjectDtos {
 private ProjectDtos() {}
 public record CreateRequest(String projectTitle,String projectDescription,List<String> skills,Long projectOwnerId,String gitHubUrl,List<Long> memberIds) {}
 public record UpdateRequest(String projectTitle,String projectDescription,List<String> skills,Long projectOwnerId,String gitHubUrl,List<Long> memberIds) {}
 /** For PATCH null means unchanged; empty lists clear skills or members. */
 public record PatchRequest(String projectTitle,String projectDescription,List<String> skills,Long projectOwnerId,String gitHubUrl,List<Long> memberIds) {}
 public record Response(Long projectId,String projectTitle,String projectDescription,List<String> skills,Long projectOwnerId,LocalDateTime projectCreatedAt,String gitHubUrl,List<Long> memberIds) {}
}