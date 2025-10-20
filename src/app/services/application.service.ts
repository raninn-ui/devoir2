import { Injectable } from '@angular/core';
import { Application } from '../model/application.model';
import { Observable, map } from 'rxjs';
import { HttpClient, HttpHeaders } from '@angular/common/http';

const httpOptions = {
headers: new HttpHeaders( {'Content-Type': 'application/json'} )
};

@Injectable({
  providedIn: 'root'
})
export class ApplicationService {

apiURL: string='http://localhost:8081/app/api/all';

  applications! : Application[]
  application! : Application;
  //editeurs! : Editeur[];
  
  constructor(private http : HttpClient) { 
   
     }

     listeApplication():Observable<Application[]>{
  
      return this.http.get<Application[]>(this.apiURL);     
    }    

    
}
