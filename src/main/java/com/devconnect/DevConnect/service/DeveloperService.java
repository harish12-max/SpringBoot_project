package com.devconnect.DevConnect.service;
import com.devconnect.DevConnect.dto.developer.DeveloperDtos.*;
import java.util.List;
public interface DeveloperService {
 List<Response> getAllDevelopers();
 Response getDeveloperById(Long id);
 List<Response> getDeveloperBySkill(String skill);
 Response createDeveloper(CreateRequest request);
 Response replaceDeveloper(Long id,UpdateRequest request);
 Response updateDeveloper(Long id,PatchRequest request);
}