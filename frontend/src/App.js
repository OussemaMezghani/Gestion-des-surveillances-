// src/App.js
import React from "react";
import {
  BrowserRouter as Router,
  Routes,
  Route,
  Navigate,
} from "react-router-dom";
import "./App.css";
import { AuthProvider, ProtectedRoute } from "./AuthContext";

import Navbar from "./components/Navbar";

// Pages
import Home from "./pages/Home";
import Enseignants from "./pages/Enseignants";
import Matieres from "./pages/Matieres";
import Grades from "./pages/Grades";
import Horaires from "./pages/Horaires";
import Seances from "./pages/Seances";
import Voeux from "./pages/Voeux";
import Login from "./pages/Login";
import Emplois from "./pages/Emplois";
import Chatbot from "./pages/Chatbot";

<Routes>
  {/* ... les autres routes ... */}
  <Route
    path="/chat"
    element={
      <ProtectedRoute>
        <Chatbot />
      </ProtectedRoute>
    }
  />
</Routes>


function App() {
  return (
    <AuthProvider>
      <div className="app-shell">
        <Router>
          <Navbar />

          <main className="app-content">
            <Routes>
              <Route path="/" element={<Home />} />
              <Route path="/login" element={<Login />} />

              <Route
                path="/enseignants"
                element={
                  <ProtectedRoute>
                    <Enseignants />
                  </ProtectedRoute>
                }
              />
              <Route
                path="/matieres"
                element={
                  <ProtectedRoute>
                    <Matieres />
                  </ProtectedRoute>
                }
              />
              <Route
                path="/grades"
                element={
                  <ProtectedRoute>
                    <Grades />
                  </ProtectedRoute>
                }
              />
              <Route
                path="/horaires"
                element={
                  <ProtectedRoute>
                    <Horaires />
                  </ProtectedRoute>
                }
              />
              <Route
                path="/seances"
                element={
                  <ProtectedRoute>
                    <Seances />
                  </ProtectedRoute>
                }
              />
              <Route
                path="/voeux"
                element={
                  <ProtectedRoute>
                    <Voeux />
                  </ProtectedRoute>
                }
              />
              <Route
              path="/emplois"
              element={
                <ProtectedRoute>
                  <Emplois />
                </ProtectedRoute>
              }
            />
            
              <Route path="*" element={<Navigate to="/" replace />} />
            </Routes>
          </main>
        </Router>
      </div>
    </AuthProvider>
    
  );
  
}



export default App;
