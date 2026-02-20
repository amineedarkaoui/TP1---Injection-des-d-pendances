package ma.amine.tp1.metier;

import ma.amine.tp1.dao.IDao;

public class MetierImplDyn implements IMetier {
    private IDao dao;

    public MetierImplDyn(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        System.out.println("Calcul de donnees...");
        return dao.getData() * 3;
    }

    @Override
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}

