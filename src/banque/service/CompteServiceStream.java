package banque.service;

import banque.model.CompteBancaire;

import java.util.List;

public class CompteServiceStream implements CompteService {

    @Override
    public long compterComptesEligibles(List<CompteBancaire> comptes) {
        return comptes.stream()
                .filter(c -> c.getSolde() >= 3000)
                .count();
    }

    @Override
    public void afficherComptesEligibles(List<CompteBancaire> comptes) {
        comptes.stream()
                .filter(c -> c.getSolde() >= 3000)
                .forEach(c -> System.out.println(c.getNumero() + " - " + c.getTitulaire()));
    }
}