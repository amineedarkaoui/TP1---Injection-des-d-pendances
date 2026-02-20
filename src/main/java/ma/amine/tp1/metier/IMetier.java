package ma.amine.tp1.metier;

import ma.amine.tp1.dao.IDao;

public interface IMetier {
    double calcul();
    void setDao(IDao dao);
}
