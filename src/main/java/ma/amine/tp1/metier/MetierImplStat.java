package ma.amine.tp1.metier;

import ma.amine.tp1.dao.DaoImpl;
import ma.amine.tp1.dao.IDao;
import org.springframework.stereotype.Component;

//@Component("m2")
public class MetierImplStat implements IMetier {
    private IDao dao = new DaoImpl();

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
