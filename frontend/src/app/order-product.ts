export interface OrderProduct {
  id: number;
  qty: number;
  product: {
    prodName: string;
    prodImage: string;
    price: number;
  };
}
