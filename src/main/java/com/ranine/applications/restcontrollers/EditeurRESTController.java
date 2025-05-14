package com.ranine.applications.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ranine.applications.entities.Editeur;
import com.ranine.applications.repos.EditeurRepository;

@RestController 
@RequestMapping("/api/edit") 
@CrossOrigin("*") 
public class EditeurRESTController {
	
	@Autowired 
	EditeurRepository editeurRepository;
	
	@RequestMapping(method=RequestMethod.GET) 
	 public List<Editeur> getAllEditeurs() 
	 { 
	  return editeurRepository.findAll(); 
	 } 
	  
	 @RequestMapping(value="/{id}",method = RequestMethod.GET) 
	 public Editeur getEditeurById(@PathVariable("id") Long id) { 
	  return editeurRepository.findById(id).get(); 
	  } 

}
