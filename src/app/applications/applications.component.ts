import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Application } from '../model/application.model';
import { ApplicationService } from '../services/application.service';

@Component({
  selector: 'app-applications',
  imports: [CommonModule],
  templateUrl: './applications.component.html',
  styleUrl: './applications.component.css'
})
export class ApplicationsComponent implements OnInit{
  applications!: Application[];

  constructor(private applicationService: ApplicationService) {
    //this.applications = applicationService.listeApplication();
     }
  ngOnInit(): void {
    this.chargerApplications();
    
  }

  chargerApplications() {
    this.applicationService.listeApplication().subscribe(apps => {
        console.log(apps);  // Check if releaseDate is being returned
        this.applications = apps;
    });
}

  

    
     
}
