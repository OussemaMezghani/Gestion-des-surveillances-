// src/pages/Grades.jsx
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

function Grades() {
  const [grades, setGrades] = useState([]);
  const [grade, setGrade] = useState("");
  const [charge, setCharge] = useState("");
  const [error, setError] = useState("");

  const charger = async () => {
    try {
      const res = await fetch(`${API_BASE}/grades`);
      if (!res.ok) throw new Error();
      const data = await res.json();
      setGrades(data);
      setError("");
    } catch (e) {
      console.error(e);
      setError("Impossible de charger les grades.");
    }
  };

  useEffect(() => {
    charger();
  }, []);

  const handleCreate = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch(`${API_BASE}/grades`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          grade,
          chargeSurveillance: Number(charge),
        }),
      });
      if (!res.ok) throw new Error();
      await charger();
      setGrade("");
      setCharge("");
    } catch (err) {
      console.error(err);
      setError("Erreur lors de la création du grade.");
    }
  };

  return (
    <div>
      <h2>Grades</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}

      <table style={{ borderCollapse: "collapse", width: "100%" }}>
        <thead>
          <tr>
            <th style={th}>ID</th>
            <th style={th}>Grade</th>
            <th style={th}>Charge de surveillance</th>
          </tr>
        </thead>
        <tbody>
          {grades.map((g) => (
            <tr key={g.idGrade}>
              <td style={td}>{g.idGrade}</td>
              <td style={td}>{g.grade}</td>
              <td style={td}>{g.chargeSurveillance}</td>
            </tr>
          ))}
          {grades.length === 0 && (
            <tr>
              <td style={td} colSpan={3}>
                Aucun grade.
              </td>
            </tr>
          )}
        </tbody>
      </table>

      <h3 style={{ marginTop: "20px" }}>Ajouter un grade</h3>
      <form onSubmit={handleCreate}>
        <div style={field}>
          <label>
            Grade :{" "}
            <input
              value={grade}
              onChange={(e) => setGrade(e.target.value)}
              required
            />
          </label>
        </div>
        <div style={field}>
          <label>
            Charge de surveillance :{" "}
            <input
              type="number"
              value={charge}
              onChange={(e) => setCharge(e.target.value)}
              required
            />
          </label>
        </div>
        <button type="submit">Enregistrer</button>
      </form>
    </div>
  );
}

export default Grades;
