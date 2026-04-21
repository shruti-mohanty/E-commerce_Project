// import { HttpClient } from '@angular/common/http';
// import { Injectable } from '@angular/core';

// @Injectable({
//   providedIn: 'root'
// })
// export class AuthService {
//   token?: string;
//   username?: string;
//   private baseurl = 'http://localhost:8081/ecommerce';
//   constructor(private http : HttpClient) { }

//   signup(user : any){
//     return this.http.post(`${this.baseurl}/register`, user);
//   }

//   login(data: any) {
//     return this.http.post(`${this.baseurl}/generateToken`, data);
//   }

//   logout(){
//     localStorage.removeItem("user");
//   }

//   isLoggedIn() : boolean {
//     return localStorage.getItem("user") != null;
//   }
// }


import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  baseUrl = "http://localhost:8081";

  constructor(private http: HttpClient) {}

  login(data: any) {
    return this.http.post(`${this.baseUrl}/generateToken`, data);
  }

  getToken() {
  if (typeof window !== 'undefined' && window.localStorage) {
    return localStorage.getItem("token");
  }
  return null;
}

  isLoggedIn(): boolean {
    return this.getToken() !== null;
  }

  logout() {
    localStorage.clear();
  }

  getCustomerId() {
  return localStorage.getItem("custId");
}
}