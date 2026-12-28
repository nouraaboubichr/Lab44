package test;

import metier.IMetier;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;
import presentation.Presentation2;
import java.util.Collections;
import static org.junit.Assert.assertEquals;

public class OcpSelectionTest {
    private double result(String profile, String target) {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext()) {
            if (profile != null) ctx.getEnvironment().setActiveProfiles(profile);
            if (target != null) ctx.getEnvironment().getPropertySources().addFirst(
                new MapPropertySource("test", Collections.singletonMap("dao.target", target)));
            ctx.register(Presentation2.class);
            ctx.refresh();
            return ctx.getBean(IMetier.class).calcul();
        }
    }

    @Test public void prod() { assertEquals(200.0, result("prod", null), 1e-6); }
    @Test public void dev() { assertEquals(300.0, result("dev", null), 1e-6); }
    @Test public void file() { assertEquals(360.0, result("file", null), 1e-6); }
    @Test public void api() { assertEquals(440.0, result("api", null), 1e-6); }
    @Test public void primary() { assertEquals(300.0, result("primary", null), 1e-6); }
    @Test public void alias() { assertEquals(440.0, result("alias", null), 1e-6); }
    @Test public void propertyDao() { assertEquals(200.0, result(null, "dao"), 1e-6); }
    @Test public void propertyDao2() { assertEquals(300.0, result(null, "dao2"), 1e-6); }
    @Test public void propertyFile() { assertEquals(360.0, result(null, "daoFile"), 1e-6); }
    @Test public void propertyApi() { assertEquals(440.0, result(null, "daoApi"), 1e-6); }
    @Test public void propertyDefault() { assertEquals(300.0, result(null, null), 1e-6); }
}
