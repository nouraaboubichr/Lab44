package dao;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("daoApi")
@Qualifier("candidate")
@Profile({"api", "default", "property", "primary", "alias"})
public class DaoApi implements IDao {
    @Override
    public double getValue() { return 220.0; }
}
