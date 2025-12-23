import React, { createContext, useState, useContext, useEffect } from "react";
import { authService } from "./apiService";

const AuthContext = createContext(null);

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    // Check if user is logged in
    const token = localStorage.getItem("token");
    const userId = localStorage.getItem("userId");
    const username = localStorage.getItem("username");

    if (token && userId && username) {
      setUser({ userId: parseInt(userId), username, token });
    }
    setLoading(false);
  }, []);

  const login = async (username, password) => {
    const response = await authService.login({ username, password });
    const { token, userId, username: userName, balance } = response.data;

    localStorage.setItem("token", token);
    localStorage.setItem("userId", userId);
    localStorage.setItem("username", userName);

    setUser({ userId, username: userName, token, balance });
    return response.data;
  };

  const register = async (username, email, password) => {
    await authService.register({ username, email, password });
  };

  const logout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("userId");
    localStorage.removeItem("username");
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout, loading }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error("useAuth must be used within AuthProvider");
  }
  return context;
};
