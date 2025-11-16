import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import {map, Observable} from "rxjs";
import {Keynote} from '../model/Keynote';
import {environment} from '../environments/environment';
@Injectable({
  providedIn: 'root'
})
export class KeynoteService {
  private apiUrl = environment.apiUrl+'/keynote-service/api/keynotes';
  constructor(private http:HttpClient) { }
  // GET all keynotes (Spring Data REST returns _embedded)
  getKeynotes(): Observable<Keynote[]> {
    return this.http.get<any>(this.apiUrl).pipe(
      map(response => response._embedded.keynotes)
    );
  }

  // GET keynote by ID
  getKeynoteById(id: number): Observable<Keynote> {
    return this.http.get<Keynote>(`${this.apiUrl}/${id}`);
  }

  // CREATE
  addKeynote(keynote: Keynote): Observable<Keynote> {
    return this.http.post<Keynote>(this.apiUrl, keynote);
  }

  // UPDATE
  updateKeynote(id: number, keynote: Keynote): Observable<Keynote> {
    return this.http.put<Keynote>(`${this.apiUrl}/${id}`, keynote);
  }

  // DELETE
  deleteKeynote(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
