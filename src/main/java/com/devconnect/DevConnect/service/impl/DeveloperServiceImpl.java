package com.devconnect.DevConnect.service.impl;
import com.devconnect.DevConnect.dto.developer.DeveloperDtos.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {
 private final DeveloperRepository repository; private final SkillRepository skills;
 public DeveloperServiceImpl(DeveloperRepository repository,SkillRepository skills){this.repository=repository;this.skills=skills;}
 @Override @Transactional(readOnly=true)
 public List<Response> getAllDevelopers(){return repository.findAll().stream().map(this::toResponse).toList();}
 @Override @Transactional(readOnly=true)
 public Response getDeveloperById(Long id){return toResponse(find(id));}
 @Override @Transactional(readOnly=true)
 public List<Response> getDeveloperBySkill(String skill){return repository.findBySkillIgnoreCase(skill).stream().map(this::toResponse).toList();}
 @Override
 public Response createDeveloper(CreateRequest r){
  if(repository.existsByEmail(r.email()))throw conflict("A developer with this email already exists");
  if(repository.existsByPhoneNumber(r.phoneNumber()))throw conflict("A developer with this phone number already exists");
  Developer d=new Developer();d.setName(r.name());d.setPhoneNumber(r.phoneNumber());d.setEmail(r.email());d.setBio(r.bio());
  d.setCity(r.city());d.setSkills(resolveSkills(r.skills()));d.setLinkedInURL(r.linkedInURL());d.setGithubInURL(r.githubInURL());d.setYearsOfExperience(r.yearsOfExperience());
  return toResponse(repository.save(d));
 }
 @Override
 public Response replaceDeveloper(Long id,UpdateRequest r){
  Developer d=find(id);checkDuplicates(r.email(),r.phoneNumber(),id);
  d.setName(r.name());d.setPhoneNumber(r.phoneNumber());d.setEmail(r.email());d.setBio(r.bio());d.setCity(r.city());
  d.setSkills(resolveSkills(r.skills()));d.setLinkedInURL(r.linkedInURL());d.setGithubInURL(r.githubInURL());d.setYearsOfExperience(r.yearsOfExperience());
  return toResponse(repository.save(d));
 }
 @Override
 public Response updateDeveloper(Long id,PatchRequest r){
  Developer d=find(id);
  if(r.email()!=null){if(repository.existsByEmailAndIdNot(r.email(),id))throw conflict("A developer with this email already exists");d.setEmail(r.email());}
  if(r.phoneNumber()!=null){if(repository.existsByPhoneNumberAndIdNot(r.phoneNumber(),id))throw conflict("A developer with this phone number already exists");d.setPhoneNumber(r.phoneNumber());}
  if(r.name()!=null)d.setName(r.name());if(r.bio()!=null)d.setBio(r.bio());if(r.city()!=null)d.setCity(r.city());
  if(r.skills()!=null)d.setSkills(resolveSkills(r.skills()));if(r.linkedInURL()!=null)d.setLinkedInURL(r.linkedInURL());
  if(r.githubInURL()!=null)d.setGithubInURL(r.githubInURL());if(r.yearsOfExperience()!=null)d.setYearsOfExperience(r.yearsOfExperience());
  return toResponse(repository.save(d));
 }
 private List<Skill> resolveSkills(List<String> names){
  if(names==null)return List.of();
  return names.stream().filter(n->n!=null&&!n.isBlank()).map(String::trim)
   .map(n->skills.findByNameIgnoreCase(n).orElseGet(()->skills.save(new Skill(n)))).distinct().toList();
 }
 private Developer find(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Developer not found: "+id));}
 private void checkDuplicates(String email,String phone,Long id){
  if(repository.existsByEmailAndIdNot(email,id))throw conflict("A developer with this email already exists");
  if(repository.existsByPhoneNumberAndIdNot(phone,id))throw conflict("A developer with this phone number already exists");
 }
 private ResponseStatusException conflict(String m){return new ResponseStatusException(HttpStatus.CONFLICT,m);}
 private Response toResponse(Developer d){return new Response(d.getId(),d.getName(),d.getPhoneNumber(),d.getEmail(),d.getBio(),d.getCity(),
  d.getSkills()==null?List.of():d.getSkills().stream().map(Skill::getName).toList(),d.getLinkedInURL(),d.getGithubInURL(),d.getYearsOfExperience(),d.getCreatedAt(),d.getUpdatedAt());}
}