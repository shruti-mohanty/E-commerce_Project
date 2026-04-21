import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CartItem } from './cartitem';
import { Order } from './order';

@Injectable({
  providedIn: 'root',
})
export class CartService {
  private baseUrl = 'http://localhost:8081/ecommerce';

  constructor(private http: HttpClient) {}

  addToCart(custId: number, prodId: number, qty: number): Observable<any> {
    return this.http.post(
      `${this.baseUrl}/cart?custId=${custId}&prodId=${prodId}&qty=${qty}`,
      {},
    );
  }

  getCartItems(custId: number): Observable<CartItem[]> {
    return this.http.get<CartItem[]>(
      `http://localhost:8081/ecommerce/cart/${custId}`,
    );
  }

  removeFromCart(cartId: number) {
    return this.http.delete(`http://localhost:8081/ecommerce/cart/${cartId}`);
  }

  getOrders(custId: number) {
    return this.http.get<Order[]>(`http://localhost:8081/ecommerce/orders/${custId}`);
  }

  placeOrder(custId: number) {
  return this.http.post(
    `http://localhost:8081/ecommerce/order/${custId}`,
    {}
  );
}
}
