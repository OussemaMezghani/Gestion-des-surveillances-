// src/pages/Enseignants.jsx
import React, { useEffect, useState } from "react";
import { API_BASE } from "../api";

const th = {
  border: "1px solid #ccc",
  padding: "6px",
  backgroundColor: "#f5f5f5",
};
const td = {
  border: "1px solid #ccc",
  padding: "6px",
};
const field = { marginBottom: "8px" };

function Enseignants() {
  const [enseignants, setEnseignants] = useState([]);
  const [nom, setNom] = useState("");
  const [prenom, setPrenom] = useState("");
  const [tel, setTel] = useState("");
  const [error, setError] = useState("");

  const charger = async () => {
    try {
      const res = await fetch(`${API_BASE}/enseignants`);
      if (!res.ok) throw new Error("HTTP " + res.status);
      const data = await res.json();
      setEnseignants(data);
      setError("");
    } catch (e) {
      console.error(e);
      setError("Impossible de charger les enseignants.");
    }
  };

  useEffect(() => {
    charger();
  }, []);

  const handleCreate = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch(`${API_BASE}/enseignants`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nom, prenom, tel }),
      });
      if (!res.ok) throw new Error("HTTP " + res.status);
      await charger();
      setNom("");
      setPrenom("");
      setTel("");
    } catch (e) {
      console.error(e);
      setError("Erreur lors de la création de l’enseignant.");
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Supprimer cet enseignant ?")) return;
    try {
      const res = await fetch(`${API_BASE}/enseignants/${id}`, {
        method: "DELETE",
      });
      if (!res.ok) throw new Error("HTTP " + res.status);
      await charger();
    } catch (e) {
      console.error(e);
      setError("Erreur lors de la suppression.");
    }
  };

  return (
    <div>
      <h2>Enseignants</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}

      <table style={{ borderCollapse: "collapse", width: "100%" }}>
        <thead>
          <tr>
            <th style={th}>ID</th>
            <th style={th}>Nom</th>
            <th style={th}>Prénom</th>
            <th style={th}>Téléphone</th>
            <th style={th}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {enseignants.map((e) => (
            <tr key={e.idEnseignant}>
              <td style={td}>{e.idEnseignant}</td>
              <td style={td}>{e.nom}</td>
              <td style={td}>{e.prenom}</td>
              <td style={td}>{e.tel}</td>
              <td style={td}>
                <button onClick={() => handleDelete(e.idEnseignant)}>
                  Supprimer
                </button>
              </td>
            </tr>
          ))}
          {enseignants.length === 0 && (
            <tr>
              <td style={td} colSpan={5}>
                Aucun enseignant.
              </td>
            </tr>
          )}
        </tbody>
      </table>

      <h3 style={{ marginTop: "20px" }}>Ajouter un enseignant</h3>
      <form onSubmit={handleCreate}>
        <div style={field}>
          <label>
            Nom :{" "}
            <input
              value={nom}
              onChange={(e) => setNom(e.target.value)}
              required
            />
          </label>
        </div>
        <div style={field}>
          <label>
            Prénom :{" "}
            <input
              value={prenom}
              onChange={(e) => setPrenom(e.target.value)}
              required
            />
          </label>
        </div>
        <div style={field}>
          <label>
            Téléphone :{" "}
            <input
              value={tel}
              onChange={(e) => setTel(e.target.value)}
              required
            />
          </label>
        </div>
        <button type="submit">Enregistrer</button>
      </form>
    </div>
  );
}

export default Enseignants;
