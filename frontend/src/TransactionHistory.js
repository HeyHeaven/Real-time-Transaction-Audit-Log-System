import React, { useState, useEffect } from "react";
import { transactionService } from "./apiService";
import { useAuth } from "./AuthContext";
import "./TransactionHistory.css";

/**
 * AI-Generated Sortable Transaction History Component
 * Features: Multi-column sorting, real-time updates, responsive design
 */
const TransactionHistory = ({ refreshTrigger }) => {
  const [transactions, setTransactions] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [sortConfig, setSortConfig] = useState({
    key: "timestamp",
    direction: "desc",
  });
  const { user } = useAuth();

  useEffect(() => {
    fetchTransactionHistory();
  }, [refreshTrigger]);

  const fetchTransactionHistory = async () => {
    setLoading(true);
    try {
      const response = await transactionService.getHistory(user.userId);
      setTransactions(response.data);
      setError("");
    } catch (err) {
      setError("Failed to load transaction history");
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  /**
   * AI-Generated: Generic sorting function for multiple column types
   */
  const handleSort = (key) => {
    let direction = "asc";
    if (sortConfig.key === key && sortConfig.direction === "asc") {
      direction = "desc";
    }
    setSortConfig({ key, direction });
  };

  /**
   * AI-Generated: Sorts transactions based on current sort config
   */
  const getSortedTransactions = () => {
    const sorted = [...transactions].sort((a, b) => {
      let aValue = a[sortConfig.key];
      let bValue = b[sortConfig.key];

      // Handle timestamp specially
      if (sortConfig.key === "timestamp") {
        aValue = new Date(aValue).getTime();
        bValue = new Date(bValue).getTime();
      }

      if (aValue < bValue) {
        return sortConfig.direction === "asc" ? -1 : 1;
      }
      if (aValue > bValue) {
        return sortConfig.direction === "asc" ? 1 : -1;
      }
      return 0;
    });
    return sorted;
  };

  const formatDate = (timestamp) => {
    return new Date(timestamp).toLocaleString("en-US", {
      year: "numeric",
      month: "short",
      day: "numeric",
      hour: "2-digit",
      minute: "2-digit",
    });
  };

  const getSortIndicator = (columnKey) => {
    if (sortConfig.key !== columnKey) return " ↕";
    return sortConfig.direction === "asc" ? " ↑" : " ↓";
  };

  if (loading) {
    return <div className="loading">Loading transaction history...</div>;
  }

  if (error) {
    return <div className="error-message">{error}</div>;
  }

  const sortedTransactions = getSortedTransactions();

  return (
    <div className="transaction-history">
      <h3>Transaction History</h3>
      {transactions.length === 0 ? (
        <p className="no-transactions">No transactions yet</p>
      ) : (
        <div className="table-container">
          <table>
            <thead>
              <tr>
                <th onClick={() => handleSort("transactionId")}>
                  ID{getSortIndicator("transactionId")}
                </th>
                <th onClick={() => handleSort("senderUsername")}>
                  Sender{getSortIndicator("senderUsername")}
                </th>
                <th onClick={() => handleSort("receiverUsername")}>
                  Receiver{getSortIndicator("receiverUsername")}
                </th>
                <th onClick={() => handleSort("amount")}>
                  Amount{getSortIndicator("amount")}
                </th>
                <th onClick={() => handleSort("timestamp")}>
                  Date{getSortIndicator("timestamp")}
                </th>
                <th>Type</th>
              </tr>
            </thead>
            <tbody>
              {sortedTransactions.map((tx) => {
                const isSent = tx.senderId === user.userId;
                return (
                  <tr
                    key={tx.transactionId}
                    className={isSent ? "sent" : "received"}
                  >
                    <td>{tx.transactionId}</td>
                    <td>{tx.senderUsername}</td>
                    <td>{tx.receiverUsername}</td>
                    <td className={isSent ? "amount-sent" : "amount-received"}>
                      {isSent ? "-" : "+"}${tx.amount.toFixed(2)}
                    </td>
                    <td>{formatDate(tx.timestamp)}</td>
                    <td>
                      <span
                        className={`badge ${isSent ? "badge-sent" : "badge-received"}`}
                      >
                        {isSent ? "Sent" : "Received"}
                      </span>
                    </td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default TransactionHistory;
