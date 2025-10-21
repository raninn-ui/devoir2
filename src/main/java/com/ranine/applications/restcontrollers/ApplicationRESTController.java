package com.ranine.applications.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ranine.applications.entities.Application;
import com.ranine.applications.services.AppService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApplicationRESTController {
	
	@Autowired
	AppService appService;

	@RequestMapping(path="all",method = RequestMethod.GET)
	public List<Application> getAllApps(){
		return appService.getAllApps();
	}
	
	@RequestMapping(value="/getbyid/{id}",method = RequestMethod.GET)
	public Application getAppById(@PathVariable("id") Long id) {	
		return appService.getApp(id);
    }
	
	@RequestMapping(path="/addapp",method = RequestMethod.POST)
	public Application createApp(@RequestBody Application application) {
		return appService.saveApp(application);
	}

	@RequestMapping(path="/updateapp",method = RequestMethod.PUT)
	public Application updateApp(@RequestBody Application application) {
		return appService.updateApp(application);
	}

	@RequestMapping(value="/delapp/{id}",method = RequestMethod.DELETE)
	public void deleteApp(@PathVariable("id") Long id)
	{
		appService.deleteAppById(id);
	}
	
	@RequestMapping(value="/appsEdit/{idEdit}",method = RequestMethod.GET)
	public List<Application> getApplicationsByEditId(@PathVariable("idEdit") Long idEdit) {
		return appService.findByEditeurIdEdit(idEdit);
	 }

	@RequestMapping(value="/appsByName/{nom}",method = RequestMethod.GET)
	public List<Application> findByNomAppContains(@PathVariable("nom") String nom) {
		return appService.findByNomAppContains(nom);
	}

	@GetMapping("/auth")
	Authentication getAuth(Authentication auth)
	{
	return auth;
	}

	

}