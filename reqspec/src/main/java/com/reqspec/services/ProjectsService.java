package com.reqspec.services;

import com.reqspec.domain.Project;
import com.reqspec.domain.User;
import com.reqspec.repositories.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Edw einai h logikh gia ta projects.
 * Krataei ta vasika gia dhmiourgia kai diagrafh.
 */
@Service
public class ProjectsService {

    private final ProjectRepository projectRepository;

    public ProjectsService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    /**
     * Fernoume ta projects pou anhkoun ston xrhsth.
     */
    public List<Project> findProjectsByOwner(Long ownerId) {
        return projectRepository.findByOwnerId(ownerId);
    }

    /**
     * Ftiaxnei neo project gia ton owner.
     */
    @Transactional
    public Project createProject(String name, String description, User owner) {
        // To owner mpainei xwrista giati erxetai apo to login.
        Project project = new Project(name, description);
        project.setOwner(owner);
        return projectRepository.save(project);
    }

    /**
     * Psaxnei project me id.
     *
     * @throws IllegalArgumentException an den vrethei project
     */
    public Project findProjectById(Long id) {
        // An den vrethei project, den afhnei na sunexisei h roh.
        return projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + id));
    }

    /**
     * Diagrafh project, ta sxetika feugoun me cascade.
     */
    @Transactional
    public void deleteProject(Long id) {
        // Ta paidia tou project diagrafontai apo ta cascade mappings.
        projectRepository.deleteById(id);
    }

    /**
     * Elegxei an o xrhsths einai ontws owner.
     */
    public boolean isOwner(Long projectId, String username) {
        // Xrhsimo gia na mhn anoigei kapoios allo project me allo id.
        Project project = findProjectById(projectId);
        return project.getOwner().getUsername().equals(username);
    }
}
