package ma.amine.tp1.pres;

import ma.amine.tp1.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PresSpringAnn {
    public static void main(String[] args) {
        ApplicationContext springContext = new AnnotationConfigApplicationContext("ma.amine.tp1");

        IMetier metier = springContext.getBean(IMetier.class);
        System.out.println(metier.calcul());
    }
}
