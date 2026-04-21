export interface CartItem {
  id: number;
  qty: number;
  customer: {
    custId: number;
    custName: string;
    phoneNo: string;
  };
  product: {
    prodId: number;
    prodName: string;
    prodDesc: string;
    price: number;
    stock: number;
    prodImage: string;
  };
}