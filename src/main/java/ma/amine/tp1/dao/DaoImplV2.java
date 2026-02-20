package ma.amine.tp1.dao;

import org.springframework.stereotype.Component;

@Component("d2")
public class DaoImplV2 implements IDao {
    @Override
    public double getData() {
        System.out.println("Getting data from Detector");
        double data = 0.11;
        return data;
    }
}
