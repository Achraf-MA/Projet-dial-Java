package banque.frais.impl;

import banque.frais.CalculFraisOperation;

public class FraisRetrait implements CalculFraisOperation {

    @Override
    public double calculer(double montant) {
        return montant * 0.02;
    }
}