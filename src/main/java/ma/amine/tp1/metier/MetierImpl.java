package ma.amine.tp1.metier;

import ma.amine.tp1.dao.DaoImpl;

public class MetierImpl implements IMetier {
    private DaoImpl dao;

    @Override
    public double calcul() {
        System.out.println("Calcul de donnees...");
        return dao.getData() * 3;
    }
}
