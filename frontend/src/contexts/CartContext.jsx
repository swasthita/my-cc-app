import React, { createContext, useContext, useState, useEffect } from 'react';
import { cartApi } from '../services/api';

const CartContext = createContext();

export const useCart = () => {
  const context = useContext(CartContext);
  if (!context) {
    throw new Error('useCart must be used within a CartProvider');
  }
  return context;
};

export const CartProvider = ({ children }) => {
  const [cartItems, setCartItems] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const fetchCartItems = async () => {
    try {
      setLoading(true);
      setError(null);
      const response = await cartApi.getItems();
      setCartItems(response.data);
    } catch (err) {
      setError('Failed to fetch cart items');
      console.error('Error fetching cart:', err);
    } finally {
      setLoading(false);
    }
  };

  const addToCart = async (productId, quantity = 1) => {
    try {
      setError(null);
      await cartApi.addItem(productId, quantity);
      await fetchCartItems();
    } catch (err) {
      setError('Failed to add item to cart');
      console.error('Error adding to cart:', err);
      throw err;
    }
  };

  const updateCartItem = async (itemId, quantity) => {
    try {
      setError(null);
      await cartApi.updateItem(itemId, quantity);
      await fetchCartItems();
    } catch (err) {
      setError('Failed to update cart item');
      console.error('Error updating cart item:', err);
      throw err;
    }
  };

  const removeFromCart = async (itemId) => {
    try {
      setError(null);
      await cartApi.removeItem(itemId);
      await fetchCartItems();
    } catch (err) {
      setError('Failed to remove item from cart');
      console.error('Error removing from cart:', err);
      throw err;
    }
  };

  const clearCart = async () => {
    try {
      setError(null);
      await cartApi.clearCart();
      setCartItems([]);
    } catch (err) {
      setError('Failed to clear cart');
      console.error('Error clearing cart:', err);
      throw err;
    }
  };

  const getCartTotal = () => {
    return cartItems.reduce((total, item) => {
      return total + (item.product.price * item.quantity);
    }, 0);
  };

  const getCartCount = () => {
    return cartItems.reduce((count, item) => count + item.quantity, 0);
  };

  useEffect(() => {
    fetchCartItems();
  }, []);

  const value = {
    cartItems,
    loading,
    error,
    addToCart,
    updateCartItem,
    removeFromCart,
    clearCart,
    refreshCart: fetchCartItems,
    getCartTotal,
    getCartCount,
  };

  return <CartContext.Provider value={value}>{children}</CartContext.Provider>;
};
