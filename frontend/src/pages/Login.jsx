// src/pages/Login.jsx
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useAuth } from "../AuthContext";

function Login() {
  const [email, setEmail] = useState("");
  const [motDePasse, setMotDePasse] = useState("");
  const [erreur, setErreur] = useState("");
  const navigate = useNavigate();
  const { login } = useAuth();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setErreur("");

    try {
      const response = await fetch("http://localhost:9090/api/auth/login", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ email, motDePasse }),
});


      if (!response.ok) {
        setErreur("Email ou mot de passe incorrect");
        return;
      }

      const data = await response.json();
      login(data);
      navigate("/voeux");
    } catch (err) {
      console.error(err);
      setErreur("Erreur de connexion au serveur");
    }
  };

  return (
    <div className="page">
      <div className="login-wrapper">
        <div className="card login-card">
          <div className="login-header">
            <h2 className="login-title">Connexion</h2>
            <p className="login-subtitle">
              Connectez-vous pour consulter votre charge de surveillance et
              saisir vos vœux.
            </p>
          </div>

          {erreur && <div className="alert alert-error">{erreur}</div>}

          <form className="form" onSubmit={handleSubmit}>
            <div className="form-row">
              <label htmlFor="email">Email</label>
              <input
                id="email"
                className="input"
                type="email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />
            </div>

            <div className="form-row">
              <label htmlFor="password">Mot de passe</label>
              <input
                id="password"
                className="input"
                type="password"
                value={motDePasse}
                onChange={(e) => setMotDePasse(e.target.value)}
                required
              />
            </div>

            <button type="submit" className="btn btn-primary">
              Se connecter
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}

export default Login;
