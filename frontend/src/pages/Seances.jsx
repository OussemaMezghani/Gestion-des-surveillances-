// src/pages/Seances.jsx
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

function Seances() {
  const [seances, setSeances] = useState([]);
  const [horaires, setHoraires] = useState([]);

  const [dateSeance, setDateSeance] = useState("");
  const [horaireId, setHoraireId] = useState("");
  const [nbSurv, setNbSurv] = useState("");
  const [error, setError] = useState("");

  const formatDate = (d) =>
    d ? new Date(d).toLocaleDateString() : "";

  const formatHoraire = (h) =>
    h ? `${h.heureDebut} - ${h.heureFin}` : "—";

  const chargerSeances = async () => {
    try {
      const res = await fetch(`${API_BASE}/seances`);
      if (!res.ok) throw new Error();
      const data = await res.json();
      setSeances(data);
      setError("");
    } catch (e) {
      console.error(e);
      setError("Impossible de charger les séances.");
    }
  };

  const chargerHoraires = async () => {
    try {
      const res = await fetch(`${API_BASE}/horaires`);
      if (!res.ok) throw new Error();
      const data = await res.json();
      setHoraires(data);
    } catch (e) {
      console.error(e);
    }
  };

  useEffect(() => {
    chargerSeances();
    chargerHoraires();
  }, []);

  const handleCreate = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch(`${API_BASE}/seances`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        // ⚠️ adapte si ton backend attend un autre format
        body: JSON.stringify({
          dateSeance,
          horaire: { idHoraire: Number(horaireId) },
          nbSurveillantsNecessaires: Number(nbSurv),
        }),
      });
      if (!res.ok) throw new Error();
      await chargerSeances();
      setDateSeance("");
      setHoraireId("");
      setNbSurv("");
    } catch (e2) {
      console.error(e2);
      setError("Erreur lors de la création de la séance.");
    }
  };

  return (
    <div>
      <h2>Séances d&apos;examen</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}

      <table style={{ borderCollapse: "collapse", width: "100%" }}>
        <thead>
          <tr>
            <th style={th}>ID</th>
            <th style={th}>Date</th>
            <th style={th}>Horaire</th>
            <th style={th}>Nb surveillants nécessaires</th>
          </tr>
        </thead>
        <tbody>
          {seances.map((s) => (
            <tr key={s.idSeance}>
              <td style={td}>{s.idSeance}</td>
              <td style={td}>{formatDate(s.dateSeance)}</td>
              <td style={td}>{formatHoraire(s.horaire)}</td>
              <td style={td}>{s.nbSurveillantsNecessaires}</td>
            </tr>
          ))}
          {seances.length === 0 && (
            <tr>
              <td style={td} colSpan={4}>
                Aucune séance.
              </td>
            </tr>
          )}
        </tbody>
      </table>

      <h3 style={{ marginTop: "20px" }}>Ajouter une séance</h3>
      <form onSubmit={handleCreate}>
        <div style={field}>
          <label>
            Date :{" "}
            <input
              type="date"
              value={dateSeance}
              onChange={(e) => setDateSeance(e.target.value)}
              required
            />
          </label>
        </div>
        <div style={field}>
          <label>
            Horaire :{" "}
            <select
              value={horaireId}
              onChange={(e) => setHoraireId(e.target.value)}
              required
            >
              <option value="">-- choisir --</option>
              {horaires.map((h) => (
                <option key={h.idHoraire} value={h.idHoraire}>
                  {h.heureDebut} - {h.heureFin}
                </option>
              ))}
            </select>
          </label>
        </div>
        <div style={field}>
          <label>
            Nb surveillants nécessaires :{" "}
            <input
              type="number"
              value={nbSurv}
              onChange={(e) => setNbSurv(e.target.value)}
              required
            />
          </label>
        </div>
        <button type="submit">Enregistrer</button>
      </form>
    </div>
  );
}

export default Seances;
