import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CartService } from '../cart.service';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-my-orders',
  standalone: true,
  imports: [CommonModule],   
  templateUrl: './my-orders.component.html',
  styleUrl: './my-orders.component.css',
})
export class MyOrdersComponent {

  orders: any[] = [];
  loading: boolean = true;

  constructor(
    private cartService: CartService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    const custId = 1;

    this.cartService.getOrders(custId).subscribe(data => {
      this.orders = data;
    });
  }
}