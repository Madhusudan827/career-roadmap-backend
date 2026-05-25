package career_roadmap_backend.service;

import career_roadmap_backend.entity.Roadmap;
import career_roadmap_backend.repository.RoadmapRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoadmapService {

    @Autowired
    private RoadmapRepository roadmapRepository;

    public Roadmap saveRoadmap(Roadmap roadmap) {
        return roadmapRepository.save(roadmap);
    }

    public List<Roadmap> getAllRoadmaps() {
        return roadmapRepository.findAll();
    }

    public List<Roadmap> getRoadmapsByRole(String role) {
        return roadmapRepository.findByRole(role);
    }
}