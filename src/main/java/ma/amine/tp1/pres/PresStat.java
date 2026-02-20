package ma.amine.tp1.pres;

import ma.amine.tp1.metier.IMetier;
import ma.amine.tp1.metier.MetierImplStat;

public class PresStat {
    public static void main(String[] args) {
        IMetier metier = new MetierImplStat();

        System.out.println(metier.calcul());
    }
}
