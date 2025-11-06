import React from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import './OrderConfirmationPage.css';

const OrderConfirmationPage = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const order = location.state?.order;

  if (!order) {
    return (
      <div className="confirmation-page">
        <div className="container">
          <div className="confirmation-card">
            <p>No order information found.</p>
            <button onClick={() => navigate('/')} className="continue-btn">
              Go to Products
            </button>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="confirmation-page">
      <div className="container">
        <div className="confirmation-card">
          <div className="success-icon">✓</div>
          <h2>Order Placed Successfully!</h2>
          <p className="order-id">Order ID: #{order.id}</p>

          <div className="order-details">
            <h3>Order Details</h3>
            <div className="detail-row">
              <span>Customer Name:</span>
              <span>{order.customerName}</span>
            </div>
            <div className="detail-row">
              <span>Email:</span>
              <span>{order.customerEmail}</span>
            </div>
            <div className="detail-row">
              <span>Shipping Address:</span>
              <span>{order.shippingAddress}</span>
            </div>
            <div className="detail-row">
              <span>Status:</span>
              <span className="status">{order.status}</span>
            </div>
            <div className="detail-row total">
              <span>Total Amount:</span>
              <span>${order.totalAmount.toFixed(2)}</span>
            </div>
          </div>

          <div className="order-items">
            <h3>Items Ordered</h3>
            {order.items.map((item) => (
              <div key={item.id} className="order-item">
                <span>
                  {item.product.name} x {item.quantity}
                </span>
                <span>${(item.price * item.quantity).toFixed(2)}</span>
              </div>
            ))}
          </div>

          <p className="confirmation-message">
            Thank you for your order! A confirmation email has been sent to {order.customerEmail}.
          </p>

          <button onClick={() => navigate('/')} className="continue-btn">
            Continue Shopping
          </button>
        </div>
      </div>
    </div>
  );
};

export default OrderConfirmationPage;
