package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequest;
import com.devconnect.DevConnect.exception.DuplicateResourceException;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

// private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();
//    private final AtomicLong counter = new AtomicLong(1);


    private  final DeveloperRepository developerRepository;
    private  final SkillRepository skillRepository;

public DeveloperServiceImpl(DeveloperRepository developerRepository,SkillRepository skillRepository){

    this.developerRepository=developerRepository;
    this.skillRepository = skillRepository;
}

//public DeveloperServiceImpl(SkillRepository skillRepository){
//    this.skillRepository=skillRepository;
//}


@Override
public List<DeveloperResponse> getAllDevelopers(){

//    return new ArrayList<>(developerStore.values());
    List<DeveloperResponse> DeveloperResponseList=new ArrayList<>();
   for(Developer developer :developerRepository.findAll()){
       DeveloperResponseList.add(DeveloperResponse.from(developer));
   }
   return DeveloperResponseList;
}

@Override
 public DeveloperResponse getDevelopersById(Long developerId){
// if (!developerStore.containsKey(developerId)) {
//            return new Developer();
//        }
//        return developerStore.get(developerId);
   Developer developer =  developerRepository.findById(developerId)
           .orElseThrow(()->new ResourceNotFoundException(
                   "Developer","id",developerId
           ));
   return DeveloperResponse.from(developer);
//    return developer.orElse(null);
}

@Override
 public List<DeveloperResponse> getDevelopersBySkill(String skill){
// List<Developer> developersWithSkill = new ArrayList<>();
//        for (Developer developer : developerStore.values()) {
//            if (developer.getSkills().contains(skill)) {
//                developersWithSkill.add(developer);
//            }
//        }
//        return developersWithSkill;
    if(skill==null || skill.isEmpty()){
        throw new IllegalArgumentException("Skill cannot be null or empty");
    }
    return developerRepository.getDeveloperBySkill(skill).stream().map(DeveloperResponse::from).toList();
}

@Override
 public DeveloperResponse createDeveloper(CreateDeveloperRequest createDeveloperRequest){
// if(getDeveloperByEmail(newDeveloper.getEmail())!=null || getDeveloperByPhoneNumber(newDeveloper.getPhoneNumber())!=null){
//  return null;
// }
//    if(developerRepository.existsByEmailOrPhoneNumber(createDeveloperRequest.getEmail(),
//            createDeveloperRequest.getPhoneNumber())){
//        throw new DuplicateResourceException();
//    }
    if(developerRepository.findByEmail(createDeveloperRequest.getEmail()).isPresent()){
            throw new DuplicateResourceException
                    ("Developer","email",createDeveloperRequest.getEmail());
    }

    if(developerRepository.findByPhoneNumber(createDeveloperRequest.getPhoneNumber()).isPresent()){
        throw new DuplicateResourceException
                ("Developer","phoneNumber",createDeveloperRequest.getPhoneNumber());
    }

    Developer newDeveloper = new Developer();
    newDeveloper.setName(createDeveloperRequest.getName());
    newDeveloper.setEmail(createDeveloperRequest.getEmail());
    newDeveloper.setPhoneNumber(createDeveloperRequest.getPhoneNumber());
    newDeveloper.setBio(createDeveloperRequest.getBio());
    newDeveloper.setGitHubUrl(createDeveloperRequest.getGitHubUrl());
    newDeveloper.setLinkedInUrl(createDeveloperRequest.getLinkedInUrl());

    Developer savedDeveloper = developerRepository.save(newDeveloper);
    return DeveloperResponse.from(savedDeveloper);

// newDeveloper.setDeveloperId(counter.getAndIncrement());
//        if (newDeveloper.getId() > 3) {
//           newDeveloper.addSkill("React");
//           newDeveloper.addSkill("Java");
//        }
//            newDeveloper.addSkill("Javascript");
//            newDeveloper.addSkill("Python");
//            newDeveloper.addSkill("Numpy");
//        developerStore.put(newDeveloper.getId(),newDeveloper);
//        return newDeveloper;
//    return developerRepository.save(newDeveloper);
}

//@Override
// public Developer getDevelopersByEmail(String email){
////   if(developerStore.containsKey(email)){
//    for(Developer developer:developerStore.values()){
//        if(developer.getEmail().equals(email)){
//            return developer;
//        }
//    }
//
//    return null;
//
//}

//@Override
// public Developer getDevelopersByPhoneNumber(String phoneNumber){
//    for(Developer developer:developerStore.values()){
//        if(developer.getPhoneNumber().equals(phoneNumber)){
//            return developer;
//        }
//    }
//
//    return null;
//}
@Override
public DeveloperResponse updateDeveloper(Long id, UpdateDeveloperRequest request){
    Developer developer = developerRepository.findById(id)
            .orElseThrow(()->new ResourceNotFoundException("Developer" ,"id",id));
    developerRepository.findByEmail(request.getEmail()).ifPresent(existing->{
        if(!existing.getId().equals(id)){
            throw new DuplicateResourceException("Developer","email",request.getEmail());
        }
    });
    developerRepository.findByPhoneNumber(request.getPhoneNumber()).ifPresent(existing->{
        if(!existing.getId().equals(id)){
            throw new DuplicateResourceException("Developer","phoneNumber",request.getPhoneNumber());
        }
    });
    developer.setName(request.getName());
    developer.setEmail(request.getEmail());
    developer.setPhoneNumber(request.getPhoneNumber());
    developer.setBio(request.getBio());
    developer.setLinkedInUrl(request.getLinkedInUrl());
    developer.setGitHubUrl(request.getGitHubUrl());
    return DeveloperResponse.from(developerRepository.save(developer));
}

@Override
public DeveloperResponse patchDeveloper(UpdateDeveloperRequest request,Long id){
    Developer developer = developerRepository.findById(id)
            .orElseThrow(()->new ResourceNotFoundException("Developer","id",id));
    if(request.getName()!=null){
        developer.setName(request.getName());
    }
    return DeveloperResponse.from(developerRepository.save(developer));

}



@Override
    public void deleteDeveloper(Long id){
    Developer developer = developerRepository.findById(id)
            .orElseThrow(()->new ResourceNotFoundException("Developer","id",id));
    developerRepository.delete(developer);
}

//public Developer addExistingSkillsToDeveloper(Long developerId,List<Long>skillIds){
//    Developer developer = developerRepository.findById(developerId)
//            .orElseThrow(()-> new RuntimeException("Developer not found :"+developerId));
//
//    List<Skill> skills = skillRepository.findAllById(skillIds);
//    developer.getSkills().addAll(skills);
//    return developerRepository.save(developer);
//
//}
}
