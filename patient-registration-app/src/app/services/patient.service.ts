import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { PatientRequest, PatientResponse, PatientStatusResponse } from '../models/patient.model';

@Injectable({
  providedIn: 'root'
})
export class PatientService {
  private baseUrl = 'http://localhost:8081/api/v1';

  constructor(private http: HttpClient) { }

  registerPatient(patient: PatientRequest): Observable<PatientResponse> {
    const headers = new HttpHeaders({
      'Content-Type': 'application/json'
    });

    return this.http.post<PatientResponse>(
      `${this.baseUrl}/patients/register`,
      patient,
      { headers }
    );
  }

  getPatientStatus(patientId: number): Observable<PatientStatusResponse> {
    return this.http.get<PatientStatusResponse>(
      `${this.baseUrl}/patients/status/${patientId}`
    );
  }
}
