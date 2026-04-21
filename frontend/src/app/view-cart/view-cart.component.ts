import { Component } from '@angular/core';
import { CartService } from '../cart.service';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-view-cart',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './view-cart.component.html',
  styleUrl: './view-cart.component.css',
})
export class ViewCartComponent {
  cartItems: any[] = [];
  totalAmount: number = 0;

  constructor(
    private cartService: CartService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    const custId = 1;

    this.cartService.getCartItems(custId).subscribe((data) => {
      this.cartItems = data;
      this.calculateTotal();
    });
  }

  calculateTotal() {
    this.totalAmount = this.cartItems.reduce(
      (sum, item) => sum + item.product.price * item.qty,
      0,
    );
  }

  removeItem(cartId: number) {
    this.cartService.removeFromCart(cartId).subscribe({
      next: () => {
        this.cartItems = this.cartItems.filter((item) => item.id !== cartId);

        this.calculateTotal();
      },
      error: (err) => {
        console.error(err);
        alert('Error removing item');
      },
    });
  }

placeOrder() {
  const custId = 1; // abhi static

  this.cartService.placeOrder(custId).subscribe({
    next: (order) => {
      alert('Order placed successfully!');

      this.cartItems = [];
      this.totalAmount = 0;
    },
    error: (err) => {
      console.error(err);
      alert('Error placing order');
    }
  });
}
}

