package dao;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("dao2")
@Qualifier("candidate")
@Profile({"dev", "default", "property", "primary"})
public class DaoImpl2 implements IDao {
    @Override
    public double getValue() { return 150.0; }
}
