package ma.amine.tp1.dao;

public class DaoImplV2 implements IDao {
    @Override
    public double getData() {
        System.out.println("Getting data from Detector");
        double data = 0.11;
        return data;
    }
}
