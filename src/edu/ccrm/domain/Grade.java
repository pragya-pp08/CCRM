// Grade.java
package edu.ccrm.domain;

public enum Grade {
    S(10.0), A(9.0), B(8.0), C(7.0), D(6.0), F(0.0);

    private final double points;

    Grade(double points) {
        this.points = points;
    }

    public double getPoints() {
        return points;
    }

    public static Grade fromScore(double score) {
        if (score >= 90) return S;
        else if (score >= 80) return A;
        else if (score >= 70) return B;
        else if (score >= 60) return C;
        else if (score >= 50) return D;
        else return F;
    }
}