import { Component, OnInit } from '@angular/core';
import { ProductService } from '../product.service';
import { CartService } from '../cart.service';
import { CommonModule } from '@angular/common';


@Component({
  selector: 'app-view-product',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './viewproduct.component.html',
})
export class ViewProductComponent implements OnInit {

  products: any[] = []; 

  constructor(
    private productService: ProductService,
    private cartService: CartService
  ) {}

  ngOnInit(): void {
    this.productService.getAllProducts().subscribe(data => {
      this.products = data;
      this.products.forEach(p => p.qty = 1);
    });
  }

  increaseQty(product: any) {
    if (product.qty < product.stock) {
      product.qty++;
    }
  }

  decreaseQty(product: any) {
    if (product.qty > 1) {
      product.qty--;
    }
  }

  addToCart(prodId: number, qty: number) {
    const custId = 1; 

    this.cartService.addToCart(custId, prodId, qty).subscribe({
      next: () => {
        alert('Product added to cart');
      },
      error: (err) => {
        console.error(err);
        alert('Error adding to cart');
      }
    });
  }
}