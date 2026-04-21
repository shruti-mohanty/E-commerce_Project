import { CommonModule } from '@angular/common';
import { Component , } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, RouterOutlet, Router } from '@angular/router';
import { AuthService } from './auth.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet,RouterLink, CommonModule, FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'Ecommerce App';
  constructor(private auth: AuthService, private router: Router) {}

  // ✅ check login
  isLoggedIn() {
    return this.auth.isLoggedIn();
  }


  logout() {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
  
}
