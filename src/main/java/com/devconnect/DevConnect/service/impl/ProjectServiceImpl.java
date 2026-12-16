package com.devconnect.DevConnect.service.impl;
import com.devconnect.DevConnect.dto.project.ProjectDtos.*;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
 private final ProjectRepository projects;private final DeveloperRepository developers;
 public ProjectServiceImpl(ProjectRepository projects,DeveloperRepository developers){this.projects=projects;this.developers=developers;}
 @Override @Transactional(readOnly=true)
 public List<Response> getAllProjects(){return projects.findAll().stream().map(this::toResponse).toList();}
 @Override @Transactional(readOnly=true)
 public Response getProjectById(Long id){return toResponse(find(id));}
 @Override @Transactional(readOnly=true)
 public List<Response> getProjectBySkill(String skill){return projects.findBySkillIgnoreCase(skill).stream().map(this::toResponse).toList();}
 @Override @Transactional(readOnly=true)
 public List<Response> getProjectByDeveloperId(Long id){if(!developers.existsById(id))throw missing("Developer not found: "+id);return projects.findByProjectOwnerId(id).stream().map(this::toResponse).toList();}
 @Override
 public Response createProject(CreateRequest r){verifyIds(r.projectOwnerId(),r.memberIds());Project p=new Project();p.setProjectTitle(r.projectTitle());p.setProjectDescription(r.projectDescription());p.setSkills(r.skills());p.setProjectOwnerId(r.projectOwnerId());p.setGitHubUrl(r.gitHubUrl());p.setMemberIds(r.memberIds());return toResponse(projects.save(p));}
 @Override
 public Response replaceProject(Long id,UpdateRequest r){Project p=find(id);verifyIds(r.projectOwnerId(),r.memberIds());p.setProjectTitle(r.projectTitle());p.setProjectDescription(r.projectDescription());p.setSkills(r.skills());p.setProjectOwnerId(r.projectOwnerId());p.setGitHubUrl(r.gitHubUrl());p.setMemberIds(r.memberIds());return toResponse(projects.save(p));}
 @Override
 public Response updateProject(Long id,PatchRequest r){Project p=find(id);if(r.projectOwnerId()!=null){verifyOwner(r.projectOwnerId());p.setProjectOwnerId(r.projectOwnerId());}if(r.memberIds()!=null){verifyMembers(r.memberIds());p.setMemberIds(r.memberIds());}if(r.projectTitle()!=null)p.setProjectTitle(r.projectTitle());if(r.projectDescription()!=null)p.setProjectDescription(r.projectDescription());if(r.skills()!=null)p.setSkills(r.skills());if(r.gitHubUrl()!=null)p.setGitHubUrl(r.gitHubUrl());return toResponse(projects.save(p));}
 private Project find(Long id){return projects.findById(id).orElseThrow(()->missing("Project not found: "+id));}
 private void verifyIds(Long owner,List<Long> members){verifyOwner(owner);verifyMembers(members);}
 private void verifyOwner(Long id){if(id==null||!developers.existsById(id))throw missing("Project owner developer was not found");}
 private void verifyMembers(List<Long> ids){if(ids!=null)for(Long id:ids)if(id==null||!developers.existsById(id))throw missing("Project member developer was not found: "+id);}
 private ResponseStatusException missing(String m){return new ResponseStatusException(HttpStatus.NOT_FOUND,m);}
 private Response toResponse(Project p){return new Response(p.getProjectId(),p.getProjectTitle(),p.getProjectDescription(),p.getSkills()==null?List.of():List.copyOf(p.getSkills()),p.getProjectOwnerId(),p.getProjectCreatedAt(),p.getGitHubUrl(),p.getMemberIds()==null?List.of():List.copyOf(p.getMemberIds()));}
}