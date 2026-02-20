package ma.amine.tp1;

import ma.amine.tp1.dao.DaoImpl;
import ma.amine.tp1.dao.DaoImplV2;
import ma.amine.tp1.dao.IDao;
import ma.amine.tp1.metier.IMetier;
import ma.amine.tp1.metier.MetierImplStat;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {
        IDao dao1 = new DaoImpl();
        IDao dao2 = new DaoImplV2();

        IMetier metier = new MetierImplStat(dao1);
        System.out.println( "Resultat: " + metier.calcul());

        System.out.println("\n===================================\n");

        metier.setDao(dao2);
        System.out.println( "Resultat: " + metier.calcul());
    }
}
