import { OrderProduct } from "./order-product";

export interface Order {
    id: number;
  orderDt: string;
  orderAmt: number;
  orderStatus: string;
  orderProducts: OrderProduct[];
}