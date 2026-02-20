package ma.amine.tp1.metier;

import ma.amine.tp1.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("m")
public class MetierImplDyn implements IMetier {
    @Autowired
    @Qualifier("d")
    private IDao dao;

    public MetierImplDyn(IDao dao) {
        this.dao = dao;
    }

    public MetierImplDyn() {}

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

