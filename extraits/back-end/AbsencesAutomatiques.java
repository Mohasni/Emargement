// Extrait adapté : à la fin d'un cours, une présence non signée devient une absence.

class AbsenceServiceImpl {

    private final EmargementRepository emargementRepository;
    private final AbsenceRepository absenceRepository;

    @Scheduled(cron = "0 * * * * *") // toutes les minutes
    @Transactional
    public void mettreAJourStatutsEmargements() {
        LocalDateTime maintenant = LocalDateTime.now();

        List<Emargement> enAttente =
                emargementRepository.findByEmargementStatut(EmargementStatut.EN_ATTENTE);

        for (Emargement emargement : enAttente) {
            Creneau creneau = emargement.getCreneau();
            if (creneau == null) {
                continue;
            }

            LocalDateTime finDuCours = LocalDateTime.of(
                    creneau.getDate(),
                    creneau.getHeureFin() != null ? creneau.getHeureFin() : creneau.getHeureDebut());

            if (!maintenant.isAfter(finDuCours)) {
                continue; // le cours n'est pas terminé, le stagiaire peut encore signer
            }

            emargement.setEmargementStatut(EmargementStatut.ABSENT);
            emargementRepository.save(emargement);

            // La tâche passe souvent : on vérifie avant de créer, pour ne jamais compter deux fois.
            boolean existe = absenceRepository.existsByEmargementIdAndUtilisateurId(
                    emargement.getId(), emargement.getUtilisateur().getId());
            if (!existe) {
                creerAbsenceDepuisEmargement(emargement.getUtilisateur().getId(), emargement.getId());
            }
        }
    }
}
