// src/pages/Horaires.jsx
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

function Horaires() {
  const [horaires, setHoraires] = useState([]);
  const [debut, setDebut] = useState("");
  const [fin, setFin] = useState("");
  const [error, setError] = useState("");

  const charger = async () => {
    try {
      const res = await fetch(`${API_BASE}/horaires`);
      if (!res.ok) throw new Error();
      const data = await res.json();
      setHoraires(data);
      setError("");
    } catch (e) {
      console.error(e);
      setError("Impossible de charger les horaires.");
    }
  };

  useEffect(() => {
    charger();
  }, []);

  const handleCreate = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch(`${API_BASE}/horaires`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ heureDebut: debut, heureFin: fin }),
      });
      if (!res.ok) throw new Error();
      await charger();
      setDebut("");
      setFin("");
    } catch (err) {
      console.error(err);
      setError("Erreur lors de la création de l’horaire.");
    }
  };

  return (
    <div>
      <h2>Horaires d&apos;épreuves</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}

      <table style={{ borderCollapse: "collapse", width: "100%" }}>
        <thead>
          <tr>
            <th style={th}>ID</th>
            <th style={th}>Heure début</th>
            <th style={th}>Heure fin</th>
          </tr>
        </thead>
        <tbody>
          {horaires.map((h) => (
            <tr key={h.idHoraire}>
              <td style={td}>{h.idHoraire}</td>
              <td style={td}>{h.heureDebut}</td>
              <td style={td}>{h.heureFin}</td>
            </tr>
          ))}
          {horaires.length === 0 && (
            <tr>
              <td style={td} colSpan={3}>
                Aucun horaire.
              </td>
            </tr>
          )}
        </tbody>
      </table>

      <h3 style={{ marginTop: "20px" }}>Ajouter un horaire</h3>
      <form onSubmit={handleCreate}>
        <div style={field}>
          <label>
            Début (ex : 08:30:00) :{" "}
            <input
              value={debut}
              onChange={(e) => setDebut(e.target.value)}
              placeholder="08:30:00"
              required
            />
          </label>
        </div>
        <div style={field}>
          <label>
            Fin (ex : 10:30:00) :{" "}
            <input
              value={fin}
              onChange={(e) => setFin(e.target.value)}
              placeholder="10:30:00"
              required
            />
          </label>
        </div>
        <button type="submit">Enregistrer</button>
      </form>
    </div>
  );
}

export default Horaires;
