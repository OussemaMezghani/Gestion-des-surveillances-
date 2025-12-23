// src/pages/Emplois.jsx
import React, { useEffect, useState } from "react";
import { useAuth } from "../AuthContext";

const API_BASE = "http://localhost:9090";

function Emplois() {
  const { user } = useAuth();

  const [voeux, setVoeux] = useState([]);
  const [erreur, setErreur] = useState("");
  const [message, setMessage] = useState("");

  useEffect(() => {
    if (!user) return;

    const fetchData = async () => {
      try {
        setErreur("");
        setMessage("");

        const resp = await fetch(
          `${API_BASE}/api/voeux/info-enseignant/${user.idEnseignant}`
        );

        if (!resp.ok) {
          const txt = await resp.text();
          throw new Error(txt || "Impossible de charger vos séances.");
        }

        const info = await resp.json();
        setVoeux(info.voeux || []);
      } catch (e) {
        console.error(e);
        setErreur(e.message || "Erreur lors du chargement de l'emploi.");
      }
    };

    fetchData();
  }, [user]);

  const handlePrint = () => {
    window.print();
  };

  const handleDelete = async (idEnseignantSeance) => {
    if (!window.confirm("Supprimer cette séance de votre emploi ?")) return;

    try {
      setErreur("");
      setMessage("");

      const resp = await fetch(
        `${API_BASE}/api/voeux/${idEnseignantSeance}`,
        { method: "DELETE" }
      );

      if (!resp.ok) {
        const txt = await resp.text();
        throw new Error(txt || "Erreur lors de la suppression.");
      }

      // suppression côté front
      setVoeux((prev) =>
        prev.filter((v) => v.idEnseignantSeance !== idEnseignantSeance)
      );
      setMessage("Séance supprimée de votre emploi.");
    } catch (e) {
      console.error(e);
      setErreur(e.message || "Erreur lors de la suppression.");
    }
  };

  if (!user) {
    return <p>Vous devez être connecté.</p>;
  }

  // Tri par date + horaire
  const voeuxTries = [...voeux].sort((a, b) => {
    const keyA = `${a.dateSeance || ""} ${a.horaire || ""}`;
    const keyB = `${b.dateSeance || ""} ${b.horaire || ""}`;
    return keyA.localeCompare(keyB);
  });

  // ---- juste pour afficher le jour à partir de la date ----
  const formatJour = (d) =>
    d
      ? new Date(d).toLocaleDateString("fr-FR", { weekday: "long" })
      : "";
  // --------------------------------------------------------

  // Infos fixes de la matière de l'enseignant
  const MATIERE_NOM = "PHP";
  const MATIERE_DATE = "2025-12-08";
  const MATIERE_HORAIRE = "08:30 - 10:30";

  return (
    <div className="page">
      <h1>Emploi de surveillance</h1>

      <p className="text-muted">
        Enseignant: <strong>{user.prenom} {user.nom}</strong>
      </p>

      {erreur && <div className="alert alert-error">{erreur}</div>}
      {message && <div className="alert alert-success">{message}</div>}

      <div className="card voeux-seances">
        <div className="emplois-header">
          <h2>Mes séances de surveillance</h2>
          <button className="btn-outline no-print" onClick={handlePrint}>
            Imprimer cet emploi
          </button>
        </div>

        {/* === Bloc avec matière + date + jour + horaire (matière de l'enseignant) === */}
        <div className="emploi-meta">
          <p>
            Matière : <strong>{MATIERE_NOM}</strong>
          </p>
          <p>
            Date : <strong>{MATIERE_DATE}</strong> – Jour :{" "}
            <strong>{formatJour(MATIERE_DATE)}</strong> – Horaire :{" "}
            <strong>{MATIERE_HORAIRE}</strong>
          </p>
        </div>
        {/* ====================================================================== */}

        {voeuxTries.length === 0 ? (
          <p className="text-muted">
            Vous n’avez encore aucune séance sélectionnée.
          </p>
        ) : (
          <div className="table-wrapper">
            <table className="table emplois-table">
              <thead>
                <tr>
                  <th>Date</th>
                  <th>Horaire</th>
                  <th className="no-print">Actions</th>
                </tr>
              </thead>
              <tbody>
                {voeuxTries.map((v) => (
                  <tr key={v.idEnseignantSeance}>
                    <td>{v.dateSeance}</td>
                    <td>{v.horaire}</td>
                    <td className="no-print">
                      <button
                        className="btn-small btn-danger"
                        onClick={() =>
                          handleDelete(v.idEnseignantSeance)
                        }
                      >
                        Supprimer
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}

export default Emplois;
