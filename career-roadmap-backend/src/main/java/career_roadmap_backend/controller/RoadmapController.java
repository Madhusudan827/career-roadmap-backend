package career_roadmap_backend.controller;

import career_roadmap_backend.entity.Roadmap;
import career_roadmap_backend.service.RoadmapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roadmaps")
@CrossOrigin("*")
public class RoadmapController {

    @Autowired
    private RoadmapService roadmapService;

    @PostMapping
    public Roadmap createRoadmap(@RequestBody Roadmap roadmap) {
        return roadmapService.saveRoadmap(roadmap);
    }

    @GetMapping
    public List<Roadmap> getAllRoadmaps() {
        return roadmapService.getAllRoadmaps();
    }

    @GetMapping("/{role}")
    public List<Roadmap> getRoadmapsByRole(@PathVariable String role) {
        return roadmapService.getRoadmapsByRole(role);
    }
}