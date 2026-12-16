package com.devconnect.DevConnect.service;
import com.devconnect.DevConnect.dto.project.ProjectDtos.*;
import java.util.List;
public interface ProjectService {
 List<Response> getAllProjects();
 Response getProjectById(Long projectId);
 List<Response> getProjectBySkill(String skill);
 List<Response> getProjectByDeveloperId(Long developerId);
 Response createProject(CreateRequest request);
 Response replaceProject(Long projectId,UpdateRequest request);
 Response updateProject(Long projectId,PatchRequest request);
}