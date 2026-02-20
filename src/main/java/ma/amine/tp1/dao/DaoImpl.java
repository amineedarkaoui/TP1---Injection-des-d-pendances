package ma.amine.tp1.dao;

import org.springframework.stereotype.Component;

@Component("d")
public class DaoImpl implements IDao {
    @Override
    public double getData() {
        System.out.println("Getting data from Database");
        double data = 15.13;
        return data;
    }
}
