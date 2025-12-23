// src/pages/Matieres.jsx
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

function Matieres() {
  const [matieres, setMatieres] = useState([]);
  const [nom, setNom] = useState("");
  const [nbPaquets, setNbPaquets] = useState("");
  const [error, setError] = useState("");

  const charger = async () => {
    try {
      const res = await fetch(`${API_BASE}/matieres`);
      if (!res.ok) throw new Error();
      const data = await res.json();
      setMatieres(data);
      setError("");
    } catch (e) {
      console.error(e);
      setError("Impossible de charger les matières.");
    }
  };

  useEffect(() => {
    charger();
  }, []);

  const handleCreate = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch(`${API_BASE}/matieres`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          nomMatiere: nom,
          nbPaquets: Number(nbPaquets),
        }),
      });
      if (!res.ok) throw new Error();
      await charger();
      setNom("");
      setNbPaquets("");
    } catch (e2) {
      console.error(e2);
      setError("Erreur lors de la création de la matière.");
    }
  };

  return (
    <div>
      <h2>Matières</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}

      <table style={{ borderCollapse: "collapse", width: "100%" }}>
        <thead>
          <tr>
            <th style={th}>ID</th>
            <th style={th}>Nom</th>
            <th style={th}>Nb paquets</th>
          </tr>
        </thead>
        <tbody>
          {matieres.map((m) => (
            <tr key={m.idMatiere}>
              <td style={td}>{m.idMatiere}</td>
              <td style={td}>{m.nomMatiere}</td>
              <td style={td}>{m.nbPaquets}</td>
            </tr>
          ))}
          {matieres.length === 0 && (
            <tr>
              <td style={td} colSpan={3}>
                Aucune matière.
              </td>
            </tr>
          )}
        </tbody>
      </table>

      <h3 style={{ marginTop: "20px" }}>Ajouter une matière</h3>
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
            Nombre de paquets :{" "}
            <input
              type="number"
              value={nbPaquets}
              onChange={(e) => setNbPaquets(e.target.value)}
              required
            />
          </label>
        </div>
        <button type="submit">Enregistrer</button>
      </form>
    </div>
  );
}

export default Matieres;
