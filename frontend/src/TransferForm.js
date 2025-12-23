import React, { useState } from "react";
import { transactionService } from "./apiService";
import "./Transfer.css";

const TransferForm = ({ onTransferSuccess }) => {
  const [receiverId, setReceiverId] = useState("");
  const [amount, setAmount] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setSuccess("");

    // Validation
    if (!receiverId || !amount) {
      setError("All fields are required");
      return;
    }

    if (parseFloat(amount) <= 0) {
      setError("Amount must be greater than 0");
      return;
    }

    setLoading(true);

    try {
      const response = await transactionService.transfer({
        receiverId: parseInt(receiverId),
        amount: parseFloat(amount),
      });

      setSuccess(
        `Successfully transferred $${response.data.amount} to user ${response.data.receiverId}`,
      );
      setReceiverId("");
      setAmount("");

      // Notify parent to refresh balance and history
      if (onTransferSuccess) {
        onTransferSuccess(response.data);
      }
    } catch (err) {
      const errorMsg = err.response?.data?.error || "Transfer failed";
      setError(errorMsg);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="transfer-card">
      <h3>Transfer Funds</h3>
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label>Receiver ID</label>
          <input
            type="number"
            value={receiverId}
            onChange={(e) => setReceiverId(e.target.value)}
            placeholder="Enter receiver's user ID"
            disabled={loading}
            required
          />
        </div>
        <div className="form-group">
          <label>Amount</label>
          <input
            type="number"
            step="0.01"
            value={amount}
            onChange={(e) => setAmount(e.target.value)}
            placeholder="Enter amount"
            disabled={loading}
            required
          />
        </div>
        {error && <div className="error-message">{error}</div>}
        {success && <div className="success-message">{success}</div>}
        <button type="submit" className="btn-primary" disabled={loading}>
          {loading ? "Processing..." : "Transfer"}
        </button>
      </form>
    </div>
  );
};

export default TransferForm;
