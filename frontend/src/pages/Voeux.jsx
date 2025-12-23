// src/pages/Voeux.jsx
import React, { useEffect, useState, useMemo } from "react";
import { useAuth } from "../AuthContext";

function Voeux() {
  const { user } = useAuth();

  const [seances, setSeances] = useState([]);
  const [voeux, setVoeux] = useState([]);
  const [chargeMax, setChargeMax] = useState(0);

  const [erreur, setErreur] = useState("");
  const [message, setMessage] = useState("");

  // nombre de séances déjà choisies par l’enseignant
  const nbSeancesChoisies = voeux.length;
  const reste = chargeMax - nbSeancesChoisies;

  // bornes fixes demandées
  const DATE_DEBUT = "2025-12-08";
  const DATE_FIN = "2025-12-13";

  // formatage jour + date
  const formatJour = (d) => {
    if (!d) return "";
    const txt = new Date(d).toLocaleDateString("fr-FR", {
      weekday: "long",
    });
    return txt.charAt(0).toUpperCase() + txt.slice(1);
  };

  const formatDate = (d) =>
    d ? new Date(d).toLocaleDateString("fr-FR") : "";

  useEffect(() => {
    if (!user) return;

    const fetchData = async () => {
      try {
        setErreur("");
        setMessage("");

        // 1) infos enseignant : charge max + voeux existants
        const respInfo = await fetch(
          `http://localhost:9090/api/voeux/info-enseignant/${user.idEnseignant}`
        );
        if (!respInfo.ok) {
          throw new Error(
            "Impossible de charger vos informations de surveillance."
          );
        }

        const info = await respInfo.json();

        setChargeMax(info.chargeMax || 0);
        setVoeux(info.voeux || []);

        // 2) séances disponibles
        const respSeances = await fetch(
          `http://localhost:9090/api/seances/disponibles/${user.idEnseignant}`
        );
        if (!respSeances.ok) {
          throw new Error("Impossible de charger les séances.");
        }

        const dataSeances = await respSeances.json();
        setSeances(dataSeances);
      } catch (e) {
        console.error(e);
        setErreur(e.message || "Erreur de chargement.");
      }
    };

    fetchData();
  }, [user]);

  // Toutes les séances entre le 08/12/2025 et le 13/12/2025
  const seancesSemaine = useMemo(
    () =>
      seances
        .filter(
          (s) =>
            s.dateSeance >= DATE_DEBUT && s.dateSeance <= DATE_FIN
        )
        .sort((a, b) =>
          `${a.dateSeance || ""} ${a.horaire || ""}`.localeCompare(
            `${b.dateSeance || ""} ${b.horaire || ""}`
          )
        ),
    [seances]
  );

  const handleChoisirSeance = async (idSeance) => {
    setErreur("");
    setMessage("");

    try {
      const resp = await fetch("http://localhost:9090/api/voeux", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          idEnseignant: user.idEnseignant,
          idSeance: idSeance,
          priorite: nbSeancesChoisies + 1,
        }),
      });

      if (!resp.ok) {
        const txt = await resp.text();
        throw new Error(txt || "Erreur lors de l’enregistrement du vœu.");
      }

      const nouveauVoeu = await resp.json();

      // met à jour les voeux
      setVoeux((prev) => [...prev, nouveauVoeu]);

      // met à jour le nombre de surveillants déjà choisis pour cette séance
      setSeances((prev) =>
        prev.map((s) =>
          s.idSeance === idSeance
            ? {
                ...s,
                nbEnseignantsChoisis:
                  (s.nbEnseignantsChoisis || 0) + 1,
              }
            : s
        )
      );

      setMessage("Vœu enregistré avec succès.");
    } catch (e) {
      console.error(e);
      setErreur(e.message || "Erreur lors de l’enregistrement du vœu.");
    }
  };

  if (!user) {
    return <p>Vous devez être connecté.</p>;
  }

  return (
    <div className="page">
      <h1>Vœux de surveillance</h1>

      <p className="text-muted">
        Connecté en tant que <strong>{user.prenom} {user.nom}</strong> (
        {user.email})
      </p>

      {erreur && <div className="alert alert-error">{erreur}</div>}
      {message && <div className="alert alert-success">{message}</div>}

      {/* Résumé de la charge */}
      <div className="card voeux-summary">
        <h2>Ma charge de surveillance</h2>
        <p>
          Charge maximale : <strong>{chargeMax}</strong> séances
        </p>
        <p>
          Séances déjà choisies :{" "}
          <strong>{nbSeancesChoisies}</strong>
        </p>
        <p>
          Séances restantes possibles :{" "}
          <strong>{Math.max(reste, 0)}</strong>
        </p>
      </div>

      {/* UNE SEULE CARTE : jours + dates + séances */}
      <div className="card voeux-seances" style={{ marginTop: 24 }}>
        <h2>Séances du 08 au 13 décembre 2025</h2>

        {seancesSemaine.length === 0 ? (
          <p className="text-muted">
            Aucune séance disponible dans cette période.
          </p>
        ) : (
          <table className="table">
            <thead>
              <tr>
                <th>Jour</th>
                <th>Date</th>
                <th>Horaire</th>
                <th>Matière</th>
                <th>Surveillants nécessaires</th>
                <th>Déjà choisis</th>
                <th>Disponibilité</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              {seancesSemaine.map((s) => {
                const seancePleine =
                  (s.nbEnseignantsChoisis || 0) >=
                  (s.nbSurveillantsNecessaires || 0);
                const plusDeCharge = reste <= 0;

                // séance PHP : 2025-12-08, 08:30 - 10:30
                const isPhpSeance =
                  s.dateSeance === "2025-12-08" &&
                  typeof s.horaire === "string" &&
                  s.horaire.startsWith("08:30");

                // désactiver si pleine, plus de charge ou séance PHP
                const disabled = seancePleine || plusDeCharge || isPhpSeance;

                const matiereDisplay = isPhpSeance
                  ? "PHP"
                  : (s.sommePaquets && s.sommePaquets !== 0
                      ? s.sommePaquets
                      : "");

                return (
                  <tr key={s.idSeance}>
                    <td>{formatJour(s.dateSeance)}</td>
                    <td>{formatDate(s.dateSeance)}</td>
                    <td>{s.horaire}</td>
                    <td>{matiereDisplay}</td>
                    <td>{s.nbSurveillantsNecessaires}</td>
                    <td>{s.nbEnseignantsChoisis || 0}</td>
                    <td>
                      {isPhpSeance ? (
                        <span className="badge badge-danger">
                          Indisponible
                        </span>
                      ) : seancePleine ? (
                        <span className="badge badge-danger">
                          Saturée
                        </span>
                      ) : (
                        <span className="badge badge-success">
                          Disponible
                        </span>
                      )}
                    </td>
                    <td>
                      <button
                        className="btn-small"
                        disabled={disabled}
                        onClick={() => handleChoisirSeance(s.idSeance)}
                      >
                        Choisir cette séance
                      </button>
                    </td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}

export default Voeux;
