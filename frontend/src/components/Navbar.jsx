// src/components/Navbar.jsx
import React from "react";
import { Link, useLocation, useNavigate } from "react-router-dom";
import { useAuth } from "../AuthContext";

function Navbar() {
  const location = useLocation();
  const navigate = useNavigate();
  const { user, isAuthenticated, logout } = useAuth();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  const isActive = (path) =>
    location.pathname === path ? "nav-link active" : "nav-link";

  return (
    <nav className="navbar">
      <div className="navbar-left">
        <div className="logo-circle">SE</div>
        <div className="logo-text">
          <div className="app-title">Gestion des surveillances</div>
          <div className="app-subtitle">Service des examens</div>
        </div>
      </div>

      <div className="navbar-center">
        <Link to="/" className={isActive("/")}>
          Accueil
        </Link>
        {isAuthenticated && (
          <>
            {/* si plus tard tu veux d'autres pages, tu les remets ici */}
            <Link to="/voeux" className={isActive("/voeux")}>
              Vœux
            </Link>
            <Link to="/emplois" className={isActive("/emplois")}>
              Emplois
            </Link>
          </>
          
        )}
      </div>

      <div className="navbar-right">
        {isAuthenticated ? (
          <>
            <span className="user-name">
             Bienvenue {user.prenom} {user.nom}
            </span>
            <button className="btn-outline" onClick={handleLogout}>
              Déconnexion
            </button>
          </>
        ) : (
          <Link to="/login" className="btn-primary">
            Connexion
          </Link>
        )}
      </div>
    </nav>
  );
}

export default Navbar;
