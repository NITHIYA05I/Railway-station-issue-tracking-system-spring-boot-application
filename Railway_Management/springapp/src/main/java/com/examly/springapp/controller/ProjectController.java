
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

  @Autowired
  private ProjectService projectService;

  @PostMapping
  public ResponseEntity<Project> addProject(@RequestBody Project project) {
    return new ResponseEntity<>(projectService.addProject(project), HttpStatus.CREATED);
  }

  @GetMapping
  public List<Project> getAllProjects() {
    return projectService.getAllProjects();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
    return projectService.getProjectById(id)
        .map(p -> new ResponseEntity<>(p, HttpStatus.OK))
        .orElse(ResponseEntity.notFound().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Project> updateProject(@PathVariable Long id, @RequestBody Project project) {
    return new ResponseEntity<>(projectService.updateProject(id, project), HttpStatus.OK);
  }


@GetMapping("/status/{status}")
public ResponseEntity<?> getProjectsByStatus(@PathVariable String status) {
  List<Project> projects = projectService.getProjectsByStatus(status);

  if (projects.isEmpty()) {
    return ResponseEntity
        .status(HttpStatus.NO_CONTENT)
        .body("No projects found with status: " + status);
  }
  return ResponseEntity.ok(projects);
}


}

