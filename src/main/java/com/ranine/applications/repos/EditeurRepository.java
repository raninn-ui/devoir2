package com.ranine.applications.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.ranine.applications.entities.Editeur;

@RepositoryRestResource(path = "edit")
@CrossOrigin("http://localhost:4200/") 
public interface EditeurRepository extends JpaRepository<Editeur, Long>{

}
