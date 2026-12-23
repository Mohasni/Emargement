// Extrait adapté : une feuille de présence PDF, avec une page par semaine choisie.

class ExportServiceImpl {

    private final CreneauRepository creneauRepository;

    private byte[] generatePdf(Session session, ExportRequest request) {
        List<Creneau> creneaux = creneauRepository.findBySessionId(session.getId());

        List<LocalDate> semaines = request.getSemaines();
        if (semaines == null || semaines.isEmpty()) {
            // Sans choix de l'utilisateur : le lundi de la semaine en cours.
            LocalDate today = LocalDate.now();
            semaines = List.of(today.minusDays(today.getDayOfWeek().getValue() - 1));
        }

        // Chaque semaine est rendue avec le même modèle Thymeleaf, puis séparée par un saut de page.
        String pages = semaines.stream()
                .map(semaine -> preparePdfModel(session, creneaux, semaine))
                .map(model -> extractBodyContent(renderThymeleaf(model)))
                .collect(Collectors.joining("<div style=\"page-break-after: always;\"></div>"));

        return convertHtmlToPdf(wrapInHtmlDocument(pages));
    }

    private byte[] convertHtmlToPdf(String html) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, null);
            builder.toStream(outputStream);
            builder.run();
            return outputStream.toByteArray();
        } catch (IOException e) {
            throw new UncheckedIOException("Impossible de générer le PDF", e);
        }
    }

    /** L'empreinte est gardée dans l'historique pour comparer un fichier à l'original. */
    private String calculateHash(byte[] content) throws NoSuchAlgorithmException {
        byte[] hash = MessageDigest.getInstance("SHA-256").digest(content);
        return HexFormat.of().formatHex(hash);
    }
}
