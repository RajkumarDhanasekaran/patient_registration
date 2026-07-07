import { Component } from '@angular/core';
import { PatientRegistrationComponent } from './patient-registration/patient-registration.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [PatientRegistrationComponent],
  template: '<app-patient-registration></app-patient-registration>'
})
export class AppComponent {
  title = 'patient-registration-app';
}
