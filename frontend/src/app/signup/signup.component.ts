import { Component } from '@angular/core';
import { AuthService } from '../auth.service';
import { Router, RouterLink, RouterModule } from '@angular/router';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-signup',
  standalone: true,
  imports: [ReactiveFormsModule,CommonModule, RouterModule],
  templateUrl: './signup.component.html',
  styleUrl: './signup.component.css'
})
export class SignupComponent {
    frm: FormGroup;
  success: boolean = false;

  constructor(private fb: FormBuilder, private router: Router) {
    this.frm = this.fb.group({
      uname: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      pwd: ['', Validators.required]
    });
  }

  doSignup() {
  if (this.frm.invalid) return;

  const data = {
    username: this.frm.value.uname,
    password: this.frm.value.pwd,
    phone: "9999999999" // optional (since form me nahi hai)
  };

  console.log("Sending signup data:", data);

  fetch("http://localhost:8081/ecommerce/register", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
  })
  .then(res => res.text())
  .then(response => {
    console.log("Signup Success:", response);
    this.success = true;

    setTimeout(() => {
      this.router.navigate(['/login']);
    }, 1500);
  })
  .catch(err => {
    console.error("Signup Error:", err);
    this.success = false;
  });
}
}
