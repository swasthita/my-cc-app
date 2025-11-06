import React, { useState } from 'react';
import { useCart } from '../contexts/CartContext';
import './ProductCard.css';

const ProductCard = ({ product }) => {
  const { addToCart } = useCart();
  const [adding, setAdding] = useState(false);
  const [added, setAdded] = useState(false);

  const handleAddToCart = async () => {
    try {
      setAdding(true);
      await addToCart(product.id, 1);
      setAdded(true);
      setTimeout(() => setAdded(false), 2000);
    } catch (error) {
      alert('Failed to add item to cart');
    } finally {
      setAdding(false);
    }
  };

  return (
    <div className="product-card">
      <div className="product-image">
        <img src={product.imageUrl} alt={product.name} />
      </div>
      <div className="product-info">
        <h3 className="product-name">{product.name}</h3>
        <p className="product-description">{product.description}</p>
        <div className="product-footer">
          <span className="product-price">${product.price.toFixed(2)}</span>
          <button
            className={`add-to-cart-btn ${added ? 'added' : ''}`}
            onClick={handleAddToCart}
            disabled={adding || product.stockQuantity === 0}
          >
            {adding ? 'Adding...' : added ? 'Added!' : 'Add to Cart'}
          </button>
        </div>
        {product.stockQuantity === 0 && (
          <p className="out-of-stock">Out of Stock</p>
        )}
        {product.stockQuantity > 0 && product.stockQuantity < 10 && (
          <p className="low-stock">Only {product.stockQuantity} left!</p>
        )}
      </div>
    </div>
  );
};

export default ProductCard;
