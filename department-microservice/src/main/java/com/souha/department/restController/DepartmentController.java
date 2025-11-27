package com.souha.department.restController;

import com.souha.department.config.Configuration;
import com.souha.department.dto.DepartmentDto;
import com.souha.department.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;
    /*private final Configuration configuration;*/

    /*@Value("${build.version:1.0.0}")
    private String buildVersion;*/

    // Injection via constructeur
    /*@Autowired*/
    public DepartmentController(DepartmentService departmentService, Configuration configuration) {
        this.departmentService = departmentService;
       /* this.configuration = configuration;*/
    }

    // Récupère un département par code
    @GetMapping("/{code}")
    public ResponseEntity<DepartmentDto> getDepByCode(@PathVariable("code") String code) {
        DepartmentDto department = departmentService.getDepartmentByCode(code);
        if (department != null) {
            return ResponseEntity.ok(department);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // Endpoint pour vérifier la version du build
    /*@GetMapping("/version")
    public ResponseEntity<String> getBuildVersion() {
        return ResponseEntity.ok(buildVersion);
    }

    // Endpoint pour récupérer les informations d'auteur depuis Configuration
    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.ok(configuration.getName() + " " + configuration.getEmail());
    }*/
}
