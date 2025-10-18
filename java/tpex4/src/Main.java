public class EssaiSegment {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java EssaiSegment <origine> <extremite> <point>");
            return;
        }

        int origine = Integer.parseInt(args[0]);
        int extremite = Integer.parseInt(args[1]);
        int point = Integer.parseInt(args[2]);

        Segment segment = new Segment(origine, extremite);

        System.out.println("Segment créé: " + segment.toString());
        System.out.println("Longueur: " + segment.longueur());

        if (segment.appartient(point)) {
            System.out.println("Le point " + point + " appartient au segment");
        } else {
            System.out.println("Le point " + point + " n'appartient pas au segment");
        }
    }
}