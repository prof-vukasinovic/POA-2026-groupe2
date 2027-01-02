package partie;

/** Score obtenu sur un niveau ou un quiz terminé. */
public class Resultat {

    private final int pointsObtenus;
    private final int pointsMax;
    private final int seuilReussite;

    public Resultat(int pointsObtenus, int pointsMax, int seuilReussite) {
        this.pointsObtenus = pointsObtenus;
        this.pointsMax = pointsMax;
        this.seuilReussite = seuilReussite;
    }

    public int getPointsObtenus() {
        return pointsObtenus;
    }

    public int getPointsMax() {
        return pointsMax;
    }

    public int getSeuilReussite() {
        return seuilReussite;
    }

    /** 0 si la série ne rapporte aucun point (on ne divise jamais par zéro). */
    public int pourcentage() {
        if (pointsMax <= 0) {
            return 0;
        }
        return pointsObtenus * 100 / pointsMax;
    }

    public boolean reussi() {
        return pourcentage() >= seuilReussite;
    }
}
