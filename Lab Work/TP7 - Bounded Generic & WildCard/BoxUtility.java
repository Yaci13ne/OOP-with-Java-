public class BoxUtility {
    public static void swapBoxContents(Box<?> box1, Box<?> box2) throws BoxException {
        if (box1.isEmpty() || box2.isEmpty()) {
            throw new BoxException("Cannot swap contents: one or both boxes are empty.");
        }

        if (!box1.getContentType().equals(box2.getContentType())) {
            throw new BoxException("Cannot swap contents: boxes do not contain the same type.");
        }

        // Manipuler le contenu de manière sécurisée avec des types bruts
        swapContentsUnchecked(box1, box2);
    }

    // Méthode utilitaire avec suppression des avertissements de types bruts
    @SuppressWarnings({ "rawtypes", "unchecked" })
    private static void swapContentsUnchecked(Box box1, Box box2) {
        Object temp = box1.getContent();
        box1.setContent(box2.getContent());
        box2.setContent(temp);
    }
}
