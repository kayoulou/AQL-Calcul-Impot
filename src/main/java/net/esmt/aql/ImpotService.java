package net.esmt.aql;

public class ImpotService {

    public double calculerSalaireNet(double brut, String situation, int nbEnfants) {
        // Validation des limites de salaire
        if (brut < 60000 || brut > 3000000) return 0;

        // Calcul des parts
        double parts = situation.equalsIgnoreCase("MARIE") ? 2.0 : 1.5;
        parts += (nbEnfants * 0.5);
        if (parts > 5.0) parts = 5.0;

        //calcul de l'Abattement 30%
        double abattement = brut * 0.30;
        if (abattement > 300000) abattement = 300000;

        // Calcul du revenu net par part
        return (brut - abattement) / parts;
    }

}
