import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { PatientService } from '../services/patient.service';
import { PatientRequest, PatientResponse, PatientStatusResponse } from '../models/patient.model';

@Component({
  selector: 'app-patient-registration',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './patient-registration.component.html',
  styleUrls: ['./patient-registration.component.css']
})
export class PatientRegistrationComponent {
  patient: PatientRequest = {
    name: '',
    address: '',
    phoneNumber: ''
  };

  patientIdToCheck: string = '';
  registrationResponse: PatientResponse | null = null;
  statusResponse: PatientStatusResponse | null = null;
  errorMessage: string = '';
  statusErrorMessage: string = '';
  isSubmitting: boolean = false;
  isCheckingStatus: boolean = false;

  nameError: string = '';
  addressError: string = '';
  phoneError: string = '';

  constructor(private patientService: PatientService) {}

  validateName(): boolean {
    if (!this.patient.name || this.patient.name.trim() === '') {
      this.nameError = 'Name is mandatory';
      return false;
    }
    if (this.patient.name.trim().length < 2) {
      this.nameError = 'Name must be at least 2 characters';
      return false;
    }
    this.nameError = '';
    return true;
  }

  validateAddress(): boolean {
    if (!this.patient.address || this.patient.address.trim() === '') {
      this.addressError = 'Address is mandatory';
      return false;
    }
    if (this.patient.address.trim().length < 5) {
      this.addressError = 'Address must be at least 5 characters';
      return false;
    }
    this.addressError = '';
    return true;
  }

  validatePhoneNumber(): boolean {
    if (!this.patient.phoneNumber || this.patient.phoneNumber.trim() === '') {
      this.phoneError = 'Phone number is mandatory';
      return false;
    }
    const phonePattern = /^[0-9]{10,15}$/;
    if (!phonePattern.test(this.patient.phoneNumber)) {
      this.phoneError = 'Phone number must be between 10 and 15 digits';
      return false;
    }
    this.phoneError = '';
    return true;
  }

  validateForm(): boolean {
    const isNameValid = this.validateName();
    const isAddressValid = this.validateAddress();
    const isPhoneValid = this.validatePhoneNumber();

    return isNameValid && isAddressValid && isPhoneValid;
  }

  onSubmit(): void {
    this.errorMessage = '';
    this.registrationResponse = null;

    if (!this.validateForm()) {
      this.errorMessage = 'Please fill all mandatory fields correctly';
      return;
    }

    this.isSubmitting = true;

    this.patientService.registerPatient(this.patient).subscribe({
      next: (response: PatientResponse) => {
        this.registrationResponse = response;
        this.isSubmitting = false;
        this.resetForm();
      },
      error: (error) => {
        this.errorMessage = error.error?.message || 'Failed to register patient. Please try again.';
        this.isSubmitting = false;
        console.error('Registration error:', error);
      }
    });
  }

  checkStatus(): void {
    this.statusErrorMessage = '';
    this.statusResponse = null;

    if (!this.patientIdToCheck || this.patientIdToCheck.trim() === '') {
      this.statusErrorMessage = 'Please enter a patient ID';
      return;
    }

    const patientId = parseInt(this.patientIdToCheck, 10);
    if (isNaN(patientId) || patientId <= 0) {
      this.statusErrorMessage = 'Please enter a valid patient ID';
      return;
    }

    this.isCheckingStatus = true;

    this.patientService.getPatientStatus(patientId).subscribe({
      next: (response: PatientStatusResponse) => {
        this.statusResponse = response;
        this.isCheckingStatus = false;
      },
      error: (error) => {
        this.statusErrorMessage = error.error?.message || 'Failed to fetch patient status. Please try again.';
        this.isCheckingStatus = false;
        console.error('Status check error:', error);
      }
    });
  }

  resetForm(): void {
    this.patient = {
      name: '',
      address: '',
      phoneNumber: ''
    };
    this.nameError = '';
    this.addressError = '';
    this.phoneError = '';
  }

  getStatusClass(): string {
    if (!this.statusResponse) return '';

    switch (this.statusResponse.status) {
      case 'SAVED':
        return 'status-saved';
      case 'PENDING':
        return 'status-pending';
      case 'FAILED':
        return 'status-failed';
      default:
        return '';
    }
  }
}
