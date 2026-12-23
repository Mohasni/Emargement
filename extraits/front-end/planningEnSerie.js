// Extrait adapté : créer plusieurs semaines de cours en une seule fois.
// Dans l'application, cette logique vit dans le formulaire de création d'un créneau.
// Elle est réécrite ici en fonctions pures, pour être lue et testée seule.

const estWeekEnd = (date) => date.getDay() === 0 || date.getDay() === 6;

export const enMinutes = (heure) => {
  const [heures, minutes] = heure.split(":").map(Number);
  return heures * 60 + minutes;
};

export const dureeEnHeures = ({ heureDebut, heureFin }) =>
  (enMinutes(heureFin) - enMinutes(heureDebut)) / 60;

export const demiJournee = (heureDebut) =>
  enMinutes(heureDebut) < 13 * 60 ? "MATIN" : "APRES_MIDI";

// toISOString() convertit en UTC et peut décaler la date d'un jour :
// on lit donc l'année, le mois et le jour locaux.
export const formaterDate = (date) => {
  const mois = String(date.getMonth() + 1).padStart(2, "0");
  const jour = String(date.getDate()).padStart(2, "0");
  return `${date.getFullYear()}-${mois}-${jour}`;
};

export function joursOuvrables(debut, fin) {
  const jours = [];
  for (let d = new Date(debut); d <= fin; d.setDate(d.getDate() + 1)) {
    if (!estWeekEnd(d)) jours.push(formaterDate(d));
  }
  return jours;
}

/**
 * Prépare la série sans rien enregistrer.
 * Toutes les vérifications passent avant la première création :
 * l'utilisateur corrige sa demande au lieu de découvrir une série incomplète.
 */
export function preparerSerie({ debut, fin, heureDebut, heureFin, module, existants }) {
  if (enMinutes(heureDebut) >= enMinutes(heureFin)) {
    return { erreur: "L'heure de fin doit être après l'heure de début" };
  }

  const type = demiJournee(heureDebut);
  const jours = joursOuvrables(debut, fin);

  if (module?.heures > 0) {
    const demandees = jours.length * dureeEnHeures({ heureDebut, heureFin });
    const utilisees = existants
      .filter((creneau) => creneau.moduleId === module.id)
      .reduce((total, creneau) => total + dureeEnHeures(creneau), 0);
    const restantes = module.heures - utilisees;

    if (demandees > restantes) {
      return { erreur: `Il faudrait ${demandees} h, il reste ${restantes} h dans ce module` };
    }
  }

  const conflit = jours.find((date) =>
    existants.some((c) => c.date === date && demiJournee(c.heureDebut) === type)
  );
  if (conflit) {
    return { erreur: `Un cours existe déjà sur cette demi-journée le ${conflit}` };
  }

  return {
    creneaux: jours.map((date) => ({ date, heureDebut, heureFin, type, moduleId: module?.id })),
  };
}
