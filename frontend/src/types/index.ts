export interface Product {
  id: number;
  name: string;
  description: string;
  price: number;
  image: string;
  stock: number;
}

export interface CartItem {
  product: Product;
  quantity: number;
}

export interface Order {
  name: string;
  email: string;
  address: string;
  items: CartItem[];
  total: number;
}
