
public class Segment {
    private int extr1;
    private int extr2;

    public Segment(int e1, int e2) {
        extr1 = e1;
        extr2 = e2;
    }

    public int getExtr1() { return extr1; }
    public int getExtr2() { return extr2; }

    public void setExtr1(int e1) { extr1 = e1; }
    public void setExtr2(int e2) { extr2 = e2; }

    // Longueur du segment
    public int longueur() {
        return Math.abs(extr2 - extr1);
    }

    public boolean appartient(int point) {
        int min = Math.min(extr1, extr2);
        int max = Math.max(extr1, extr2);
        return point >= min && point <= max;
    }

    @Override
    public String toString() {
        return "segment (" + extr1 + ", " + extr2 + ")";
    }
}
