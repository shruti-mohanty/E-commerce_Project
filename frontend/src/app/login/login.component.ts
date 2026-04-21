import { Component } from '@angular/core';
import { ProductService } from '../product.service';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
frm:FormGroup;
  
  res:boolean =false;
 
  constructor(private fb:FormBuilder, private auth: AuthService, private router:Router) { 
    this.frm = this.fb.group({
      uname:['', Validators.required],
      pwd : ['', Validators.required]
    });
  }

  // doLogin(){
  //   console.log(this.frm.value);
  //   let uname = this.frm.value.uname;
  //   let pwd = this.frm.value.pwd;
  //   console.log(uname, pwd);

  //   this.auth.login({ username: uname, password: pwd }).subscribe({
  //     next: (response:any) => {   
  //       this.res = true;
  //       let token = response.token;
  //       console.log('Login successful, token:', response, token);
  //       //localStorage.setItem('token', response.token);
  //       //localStorage.setItem('username', response.username);
  //       this.auth.token=response.token;
  //       this.auth.username=response.username;
  //       this.router.navigate(['/viewproduct']);
  //     },
  //     error:(error: any) => {
  //       console.error('Login failed:', error);
  //       this.res = false;
  //     }
  //   });
  // }

  doLogin() {
  if (this.frm.invalid) return;

  const data = {
    username: this.frm.value.uname,
    password: this.frm.value.pwd
  };

  this.auth.login(data).subscribe({
    next: (response: any) => {
      console.log("SUCCESS", response);

      // ✅ MUST
      localStorage.setItem("token", response.token);
      localStorage.setItem("username", response.username);

      this.router.navigate(['/viewproduct']);
    },
    error: (err) => {
      console.error("ERROR", err);
      alert("Invalid credentials");
    }
  });
}
}