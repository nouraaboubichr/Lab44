package dao;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("dao")
@Qualifier("candidate")
@Profile({"prod", "default", "property", "primary"})
public class DaoImpl implements IDao {
    @Override
    public double getValue() { return 100.0; }
}
