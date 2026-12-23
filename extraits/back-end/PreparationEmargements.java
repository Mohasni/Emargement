// Extrait adapté : créer un cours prépare aussitôt la feuille de présence.

class CreneauServiceImpl {

    private final CreneauRepository creneauRepository;
    private final SessionRepository sessionRepository;
    private final InscriptionRepository inscriptionRepository;
    private final EmargementRepository emargementRepository;
    private final CreneauMapper creneauMapper;

    // Tout réussit ou rien n'est enregistré : jamais de cours sans feuille de présence.
    @Transactional
    public CreneauResponse createCreneau(CreneauRequest request) {
        Session session = sessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new ResourceNotFoundException("Session", request.getSessionId()));

        Creneau creneau = creneauMapper.toEntity(request);
        creneau.setSession(session);
        Creneau savedCreneau = creneauRepository.save(creneau);

        // Le premier cours fait démarrer la session.
        if (session.getStatut() == SessionStatut.PLANIFIEE) {
            session.setStatut(SessionStatut.EN_COURS);
            sessionRepository.save(session);
        }

        for (Inscription inscription : inscriptionRepository.findBySessionId(session.getId())) {
            Utilisateur stagiaire = inscription.getUtilisateur();

            boolean existe = emargementRepository.existsByUtilisateurIdAndCreneauId(
                    stagiaire.getId(), savedCreneau.getId());
            if (existe) {
                continue;
            }

            // La ligne existe avant la signature : une présence manquante reste visible.
            emargementRepository.save(Emargement.builder()
                    .utilisateur(stagiaire)
                    .creneau(savedCreneau)
                    .emargementStatut(EmargementStatut.EN_ATTENTE)
                    .signatureData(false)
                    .build());
        }

        return creneauMapper.toResponse(savedCreneau);
    }
}
