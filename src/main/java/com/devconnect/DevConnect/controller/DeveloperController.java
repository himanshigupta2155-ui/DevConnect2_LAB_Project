package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
//import service.DeveloperService;
import com.devconnect.DevConnect.service.DeveloperService;

import java.util.List;

//@RestController
//@RequestMapping("/api/v1/developers")
//public class DeveloperController {
//
//    // ─── In-Memory Storage ────────────────────────────────────────
//    // ConcurrentHashMap is thread-safe — safe for concurrent requests
//    // AtomicLong is thread-safe for ID generation
//    // WARNING: All data is lost when the server restarts!
//    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();
//    private final AtomicLong idCounter = new AtomicLong(1);
//
//    @GetMapping("/{id}")
//    public Developer getDeveloperById(@PathVariable Long id) {
//        return new Developer();
//    }
//
//    @GetMapping("/{skill1}/{skill2}")
//    public List<Developer> getDevelopersBySkills(@PathVariable String skill1, @PathVariable String skill2) {
//        return new ArrayList<>();
//    }
//
//    // GET /api/v1/developes/search?skill=Java&city=Bangalore&count=15
//    @GetMapping("/search")
//    public List<Developer> getDevelopersBySkillAndLocation(
//             @RequestParam String skill,
//             @RequestParam(required = false) String city,
//             @RequestParam(defaultValue = "10") int count) {
//        return new ArrayList<>();
//    }
//
//
//    // Body: {"name":"Riya","email":"riya@test.com","skills":["Java"]}
//    @PostMapping
//    public Developer createDeveloper(@RequestBody Developer developer) {
//        System.out.println(developer.getName());
//        System.out.println(developer.getEmail());
//
//        return developer;
//    }
//
//}

    @RequestMapping("/api/v1/developers")
    @RestController
    public class DeveloperController {
//    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();
//    private final AtomicLong counter = new AtomicLong(1);

//    DeveloperService developerService = new DeveloperServiceImpl();
    DeveloperService developerService;

    public DeveloperController(DeveloperService developerService){

        this.developerService=developerService;
    }
    @GetMapping
    public ResponseEntity<List<DeveloperResponse>> getDevelopers() {
//        return new ArrayList<>(developerStore.values());
//         return developerService.getAllDevelopers();
        List<DeveloperResponse> allDevelopers = developerService.getAllDevelopers();
//        if(allDevelopers==null || allDevelopers.isEmpty()){
//            return ResponseEntity.notFound().build();
//        }
        return ResponseEntity.ok(allDevelopers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponse> getDeveloperById(@PathVariable Long id) {
//        if (!developerStore.containsKey(id)) {
//            return new Developer();
//        }
//        return developerStore.get(id);
        DeveloperResponse developer = developerService.getDevelopersById(id);
//        if(developer.isEmpty()){
//            ResponseEntity.notFound().build();
//        }
        return ResponseEntity.ok(developer);

    }

    @GetMapping("/search")
    public ResponseEntity<List<DeveloperResponse>> getDeveloperBySkill(@RequestParam(required = false) String skill,
                                               @RequestParam(required = false) String name,
                                               @RequestParam(defaultValue = "10") int count) {
//        List<Developer> developersWithSkill = new ArrayList<>();
//        for (Developer developer : developerStore.values()) {
//            if (developer.getSkills().contains(skill)) {
//                developersWithSkill.add(developer);
//            }
//        }
//        return developersWithSkill;
        List<DeveloperResponse> developers =  developerService.getDevelopersBySkill(skill);
//        if(developers==null || developers.isEmpty()){
//            return ResponseEntity.notFound().build();
//        }
        return ResponseEntity.ok(developers);
    }

    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper(
            @Valid @RequestBody CreateDeveloperRequest createDeveloperRequest) {
//        System.out.println("POST method called");
//        developer.setId(counter.getAndIncrement());
//        if (developer.getId() > 3) {
//            developer.addSkill("React");
//            developer.addSkill("Java");
//        }
//        developer.addSkill("Javascript");
//        developer.addSkill("Python");
//        developer.addSkill("Numpy");
//        developerStore.put(developer.getId(),developer);
//        return developer;

//    }
        DeveloperResponse response =  developerService.createDeveloper(createDeveloperRequest);
//        if(response==null){
//            return ResponseEntity.status(HttpStatus.CONFLICT).build();
//        }
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
        public ResponseEntity<DeveloperResponse> updateDeveloper(@PathVariable Long id,
                                                                 @Valid @RequestBody UpdateDeveloperRequest request){
        DeveloperResponse developer = developerService.updateDeveloper(id,request);
        return ResponseEntity.ok(developer);
    }

    @PatchMapping("/{id}")
        public ResponseEntity<DeveloperResponse> patchDeveloper(@PathVariable Long id,
                                                                @RequestBody UpdateDeveloperRequest request){
        DeveloperResponse developer = developerService.patchDeveloper(request,id);
        return ResponseEntity.ok(developer);

    }
}