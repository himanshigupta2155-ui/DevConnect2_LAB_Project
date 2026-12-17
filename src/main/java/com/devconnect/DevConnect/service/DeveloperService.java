package com.devconnect.DevConnect.service;


import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequest;
import com.devconnect.DevConnect.model.Developer;

import java.util.List;

public interface DeveloperService {
    public List<DeveloperResponse> getAllDevelopers();

    public DeveloperResponse getDevelopersById(Long developerId);

    public List<DeveloperResponse> getDevelopersBySkill(String skill);


    public DeveloperResponse createDeveloper(CreateDeveloperRequest request);

    public DeveloperResponse updateDeveloper(Long id, UpdateDeveloperRequest request);

    public DeveloperResponse patchDeveloper(UpdateDeveloperRequest request,Long id);

    public void deleteDeveloper(Long id);

//    public List<DeveloperResponse> searchBySkill(String skill);

//    public List<Developer> searchByName(String name);

//    public Developer getDeveloperByEmail(String email);
//    public Developer getDeveloperByPhoneNumber(String phoneNumber);



//    public DeveloperResponse createDeveloper(CreateDeveloperRequest createDeveloperRequest);

}
