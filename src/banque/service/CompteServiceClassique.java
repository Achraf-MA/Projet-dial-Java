package banque.service;

import banque.model.CompteBancaire;

import java.util.List;

public class CompteServiceClassique implements CompteService {

    @Override
    public long compterComptesEligibles(List<CompteBancaire> comptes) {
        long compteur = 0;
        for (CompteBancaire c : comptes) {
            if (c.getSolde() > 0) {
                compteur++;
            }
        }
        return compteur;
    }
}