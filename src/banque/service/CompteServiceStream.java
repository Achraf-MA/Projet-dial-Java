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
}