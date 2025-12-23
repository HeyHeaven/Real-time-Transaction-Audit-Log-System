import React, { useState, useEffect } from "react";
import { useAuth } from "./AuthContext";
import { transactionService } from "./apiService";
import TransferForm from "./TransferForm";
import TransactionHistory from "./TransactionHistory";
import "./Dashboard.css";

const Dashboard = () => {
  const { user, logout } = useAuth();
  const [balance, setBalance] = useState(0);
  const [refreshHistory, setRefreshHistory] = useState(0);

  useEffect(() => {
    fetchBalance();
  }, []);

  const fetchBalance = async () => {
    try {
      const response = await transactionService.getBalance(user.userId);
      setBalance(response.data.balance);
    } catch (err) {
      console.error("Failed to fetch balance:", err);
    }
  };

  const handleTransferSuccess = (transferData) => {
    // Update balance from transfer response
    setBalance(transferData.senderBalance);

    // Trigger history refresh
    setRefreshHistory((prev) => prev + 1);
  };

  return (
    <div className="dashboard">
      <nav className="navbar">
        <div className="nav-content">
          <h1>Transaction System</h1>
          <div className="nav-right">
            <span className="username">Welcome, {user.username}</span>
            <button onClick={logout} className="btn-logout">
              Logout
            </button>
          </div>
        </div>
      </nav>

      <div className="dashboard-content">
        <div className="balance-card">
          <h2>Current Balance</h2>
          <div className="balance-amount">${balance.toFixed(2)}</div>
          <p className="user-id">User ID: {user.userId}</p>
        </div>

        <TransferForm onTransferSuccess={handleTransferSuccess} />

        <TransactionHistory refreshTrigger={refreshHistory} />
      </div>
    </div>
  );
};

export default Dashboard;
