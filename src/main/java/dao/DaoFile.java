package dao;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("daoFile")
@Qualifier("candidate")
@Profile({"file", "default", "property", "primary"})
public class DaoFile implements IDao {
    @Override
    public double getValue() { return 180.0; }
}
