// Tests écrits pour cette vitrine, afin de pouvoir essayer l'extrait.
import test from "node:test";
import assert from "node:assert/strict";
import { preparerSerie } from "./planningEnSerie.js";

const demande = {
  debut: new Date(2026, 5, 4), // jeudi 4 juin 2026
  fin: new Date(2026, 5, 9), // mardi 9 juin 2026
  heureDebut: "09:00",
  heureFin: "12:00",
  module: { id: "java", heures: 35 },
  existants: [],
};

test("ignore le week-end", () => {
  const { creneaux } = preparerSerie(demande);
  assert.deepEqual(
    creneaux.map((c) => c.date),
    ["2026-06-04", "2026-06-05", "2026-06-08", "2026-06-09"]
  );
});

test("refuse de dépasser les heures du module", () => {
  const { erreur } = preparerSerie({ ...demande, module: { id: "java", heures: 10 } });
  assert.equal(erreur, "Il faudrait 12 h, il reste 10 h dans ce module");
});

test("compte les heures déjà planifiées", () => {
  const existants = [
    { date: "2026-06-01", heureDebut: "13:00", heureFin: "16:30", moduleId: "java" },
  ];
  const { erreur } = preparerSerie({ ...demande, module: { id: "java", heures: 15 }, existants });
  assert.equal(erreur, "Il faudrait 12 h, il reste 11.5 h dans ce module");
});

test("refuse deux cours sur la même demi-journée", () => {
  const existants = [{ date: "2026-06-05", heureDebut: "10:00", heureFin: "12:00" }];
  const { erreur } = preparerSerie({ ...demande, existants });
  assert.match(erreur, /2026-06-05/);
});

test("accepte un cours le matin si l'après-midi est pris", () => {
  const existants = [{ date: "2026-06-05", heureDebut: "13:00", heureFin: "16:00" }];
  assert.equal(preparerSerie({ ...demande, existants }).creneaux.length, 4);
});

test("refuse un horaire inversé", () => {
  const { erreur } = preparerSerie({ ...demande, heureDebut: "14:00", heureFin: "13:00" });
  assert.equal(erreur, "L'heure de fin doit être après l'heure de début");
});
