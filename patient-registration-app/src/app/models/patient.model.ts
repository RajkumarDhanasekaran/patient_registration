export interface PatientRequest {
  name: string;
  address: string;
  phoneNumber: string;
}

export interface PatientResponse {
  patientId: number;
  name: string;
  address: string;
  phoneNumber: string;
  status: string;
  message: string;
}

export interface PatientStatusResponse {
  patientId: number;
  status: string;
  message: string;
}
