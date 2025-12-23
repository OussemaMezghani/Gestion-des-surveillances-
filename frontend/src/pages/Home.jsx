// src/pages/Home.jsx
import React from "react";


function Home() {
  return (
    <div>
      <h2>Accueil</h2>
      <p>
        Cette application permet d&apos;automatiser la gestion des surveillances
        d&apos;examens :
      </p>
      <ul>
        <li>Gestion des enseignants et de leurs grades</li>
        <li>Gestion du calendrier des séances d&apos;examen</li>
        <li>Expression des vœux de surveillance par les enseignants</li>
        <li>Affectation des surveillants aux séances</li>
      </ul>
      <p>
        Chaque enseignant se connecte avec son email et son mot de passe pour
        consulter sa charge de surveillance et saisir ses vœux.
      </p>
    </div>
  );
}

export default Home;
