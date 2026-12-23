// Extrait adapté : intégrer FullCalendar, une bibliothèque hors React, dans un composant React.
import { useEffect, useRef } from "react";
import { Calendar } from "@fullcalendar/core";
import dayGridPlugin from "@fullcalendar/daygrid";
import timeGridPlugin from "@fullcalendar/timegrid";
import interactionPlugin from "@fullcalendar/interaction";

// Le même code couleur que dans les maquettes et les tableaux.
const COULEURS = {
  CONFIRMEE: "#3b82f6",
  EN_ATTENTE: "#eab308",
  ANNULE: "#ef4444",
};

const versEvenement = (creneau) => ({
  id: creneau.id,
  title: creneau.nomCreneau || "Cours",
  start: `${creneau.date}T${creneau.heureDebut}`,
  end: `${creneau.date}T${creneau.heureFin}`,
  backgroundColor: COULEURS[creneau.creneauStatut],
  borderColor: "transparent",
});

export default function CalendrierCreneaux({ creneaux, onCreneauClick }) {
  const conteneur = useRef(null);

  useEffect(() => {
    const calendrier = new Calendar(conteneur.current, {
      plugins: [dayGridPlugin, timeGridPlugin, interactionPlugin],
      initialView: "timeGridWeek",
      headerToolbar: {
        left: "prev,next today",
        center: "title",
        right: "dayGridMonth,timeGridWeek",
      },
      buttonText: { today: "Aujourd'hui", month: "Mois", week: "Semaine" },
      locale: "fr",
      firstDay: 1,
      slotMinTime: "08:00:00",
      slotMaxTime: "18:00:00",
      allDaySlot: false,
      nowIndicator: true,
      events: creneaux.map(versEvenement),
      eventClick: ({ event }) => {
        const creneau = creneaux.find((c) => c.id === event.id);
        if (creneau) onCreneauClick?.(creneau);
      },
    });

    calendrier.render();

    // Sans ce nettoyage, chaque mise à jour laisserait un ancien calendrier en mémoire.
    return () => calendrier.destroy();
  }, [creneaux, onCreneauClick]);

  return <div ref={conteneur} className="p-4" />;
}
