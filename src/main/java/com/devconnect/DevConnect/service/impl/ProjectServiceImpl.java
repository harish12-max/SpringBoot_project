package com.devconnect.DevConnect.service.impl;
import com.devconnect.DevConnect.dto.project.ProjectDtos.*;
import com.devconnect.DevConnect.model.*;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
 private final ProjectRepository projects;private final DeveloperRepository developers;private final SkillRepository skills;
 public ProjectServiceImpl(ProjectRepository projects,DeveloperRepository developers,SkillRepository skills){this.projects=projects;this.developers=developers;this.skills=skills;}
 @Override @Transactional(readOnly=true)
 public List<Response> getAllProjects(){return projects.findAll().stream().map(this::toResponse).toList();}
 @Override @Transactional(readOnly=true)
 public Response getProjectById(Long id){return toResponse(find(id));}
 @Override @Transactional(readOnly=true)
 public List<Response> getProjectBySkill(String skill){return projects.findBySkillIgnoreCase(skill).stream().map(this::toResponse).toList();}
 @Override @Transactional(readOnly=true)
 public List<Response> getProjectByDeveloperId(Long id){findDeveloper(id);return projects.findByDeveloperId(id).stream().map(this::toResponse).toList();}
 @Override
 public Response createProject(CreateRequest r){
  Project p=new Project();p.setProjectTitle(r.projectTitle());p.setProjectDescription(r.projectDescription());p.setSkills(r.skills());
  p.setProjectOwner(findDeveloper(r.projectOwnerId()));p.setTechStack(resolveSkills(r.skills()));setMembers(p,r.memberIds());p.setGitHubUrl(r.gitHubUrl());
  return toResponse(projects.save(p));
 }
 @Override
 public Response replaceProject(Long id,UpdateRequest r){
  Project p=find(id);p.setProjectTitle(r.projectTitle());p.setProjectDescription(r.projectDescription());p.setSkills(r.skills());
  p.setProjectOwner(findDeveloper(r.projectOwnerId()));p.setTechStack(resolveSkills(r.skills()));setMembers(p,r.memberIds());p.setGitHubUrl(r.gitHubUrl());
  return toResponse(projects.save(p));
 }
 @Override
 public Response updateProject(Long id,PatchRequest r){
  Project p=find(id);
  if(r.projectOwnerId()!=null)p.setProjectOwner(findDeveloper(r.projectOwnerId()));
  if(r.memberIds()!=null)setMembers(p,r.memberIds());
  if(r.projectTitle()!=null)p.setProjectTitle(r.projectTitle());
  if(r.projectDescription()!=null)p.setProjectDescription(r.projectDescription());
  if(r.skills()!=null){p.setSkills(r.skills());p.setTechStack(resolveSkills(r.skills()));}
  if(r.gitHubUrl()!=null)p.setGitHubUrl(r.gitHubUrl());
  return toResponse(projects.save(p));
 }
 private void setMembers(Project project,List<Long> ids){
  List<ProjectMember> members=new ArrayList<>();List<Long> resolvedIds=new ArrayList<>();
  if(ids!=null)for(Long id:ids){
   Developer developer=findDeveloper(id);if(resolvedIds.contains(id))continue;
   ProjectMember member=new ProjectMember();member.setDeveloper(developer);member.setProject(project);member.setRole(ProjectMemberRole.MEMBER);
   members.add(member);resolvedIds.add(id);
  }
  project.setMembers(members);project.setMemberIds(resolvedIds);
 }
 private List<Skill> resolveSkills(List<String> names){
  if(names==null)return List.of();
  return names.stream().filter(n->n!=null&&!n.isBlank()).map(String::trim)
   .map(n->skills.findByNameIgnoreCase(n).orElseGet(()->skills.save(new Skill(n)))).distinct().toList();
 }
 private Developer findDeveloper(Long id){if(id==null)throw missing("Developer ID is required");return developers.findById(id).orElseThrow(()->missing("Developer not found: "+id));}
 private Project find(Long id){return projects.findById(id).orElseThrow(()->missing("Project not found: "+id));}
 private ResponseStatusException missing(String m){return new ResponseStatusException(HttpStatus.NOT_FOUND,m);}
 private Response toResponse(Project p){
  List<Long> ids=p.getMembers()==null?List.of():p.getMembers().stream().map(m->m.getDeveloper().getId()).toList();
  return new Response(p.getProjectId(),p.getProjectTitle(),p.getProjectDescription(),p.getSkills()==null?List.of():List.copyOf(p.getSkills()),
   p.getProjectOwner()==null?null:p.getProjectOwner().getId(),p.getProjectCreatedAt(),p.getGitHubUrl(),ids);
 }
}