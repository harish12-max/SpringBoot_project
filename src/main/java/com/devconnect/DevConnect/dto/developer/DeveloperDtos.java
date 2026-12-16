package com.devconnect.DevConnect.dto.developer;
import java.time.LocalDateTime;
import java.util.List;
public final class DeveloperDtos {
 private DeveloperDtos() {}
 public record CreateRequest(String name,String phoneNumber,String email,String bio,String city,List<String> skills,String linkedInURL,String githubInURL,Double yearsOfExperience) {}
 public record UpdateRequest(String name,String phoneNumber,String email,String bio,String city,List<String> skills,String linkedInURL,String githubInURL,Double yearsOfExperience) {}
 /** For PATCH null means unchanged; an empty skills list clears skills. */
 public record PatchRequest(String name,String phoneNumber,String email,String bio,String city,List<String> skills,String linkedInURL,String githubInURL,Double yearsOfExperience) {}
 public record Response(Long id,String name,String phoneNumber,String email,String bio,String city,List<String> skills,String linkedInURL,String githubInURL,Double yearsOfExperience,LocalDateTime createdAt,LocalDateTime updatedAt) {}
}