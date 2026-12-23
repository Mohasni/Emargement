// Extrait adapté : deux modules d'une même formation ne peuvent pas se chevaucher.

interface ModuleRepository extends JpaRepository<Module, UUID> {

    // Deux périodes se chevauchent si chacune commence avant la fin de l'autre.
    // Le module en cours de modification est exclu : il ne doit pas se bloquer lui-même.
    @Query("SELECT m FROM Module m WHERE m.formation.id = :formationId " +
           "AND (:excludeModuleId IS NULL OR m.id != :excludeModuleId) " +
           "AND m.dateDebut <= :dateFin " +
           "AND m.dateFin >= :dateDebut")
    List<Module> findOverlappingModules(UUID formationId, LocalDate dateDebut,
                                        LocalDate dateFin, UUID excludeModuleId);
}

class ModuleServiceImpl {

    private final ModuleRepository moduleRepository;

    /** Vérifie les dates et nomme les modules en conflit, pour que l'utilisateur sache quoi corriger. */
    private void checkOverlappingDates(UUID formationId, LocalDate dateDebut,
                                       LocalDate dateFin, UUID excludeModuleId) {
        if (dateDebut == null || dateFin == null) {
            return;
        }

        List<Module> overlapping = moduleRepository.findOverlappingModules(
                formationId, dateDebut, dateFin, excludeModuleId);

        if (!overlapping.isEmpty()) {
            String moduleNames = overlapping.stream()
                    .map(Module::getNom)
                    .collect(Collectors.joining(", "));
            throw new ResourceConflictException(
                    "Les dates sélectionnées chevauchent la période d'un autre module (" + moduleNames + ")");
        }
    }

    /** Un module dont la date de fin est passée devient « terminé », sans action de l'utilisateur. */
    private Module updateModuleStatusByDate(Module module) {
        if (module.getDateFin() == null) {
            return module;
        }

        if (module.getDateFin().isBefore(LocalDate.now()) && module.getStatut() != ModuleStatut.TERMINE) {
            module.setStatut(ModuleStatut.TERMINE);
            moduleRepository.save(module);
        }
        return module;
    }
}
