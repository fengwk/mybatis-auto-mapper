package fun.fengwk.automapper.processor.mapper;

import fun.fengwk.automapper.annotation.DBType;
import fun.fengwk.automapper.processor.AutoMapperException;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * @author fengwk
 */
public class GlobalConfigTest {

    private static final String DB_TYPE_KEY = "fun.fengwk.automapper.annotation.AutoMapper.dbType";

    @Test
    public void testValidDBType() throws IOException {
        GlobalConfig config = new GlobalConfig();
        config.load(new ByteArrayInputStream((DB_TYPE_KEY + "=POSTGRESQL").getBytes(StandardCharsets.UTF_8)));

        assert config.getDBType() == DBType.POSTGRESQL;
    }

    @Test
    public void testMissingDBType() throws IOException {
        GlobalConfig config = new GlobalConfig();
        config.load(new ByteArrayInputStream("other.key=value".getBytes(StandardCharsets.UTF_8)));

        assert config.getDBType() == null;
    }

    @Test
    public void testInvalidDBTypeFailsFast() throws IOException {
        GlobalConfig config = new GlobalConfig();
        config.load(new ByteArrayInputStream((DB_TYPE_KEY + "=ORACLE").getBytes(StandardCharsets.UTF_8)));

        try {
            config.getDBType();
            assert false : "expected AutoMapperException for invalid dbType";
        } catch (AutoMapperException e) {
            String message = e.getMessage();
            assert message != null && message.contains("ORACLE") : message;
            assert message.contains(GlobalConfig.RESOURCE_PATH) : message;
            assert message.contains("MYSQL") && message.contains("POSTGRESQL")
                && message.contains("SQLITE") && message.contains("SQL92") : message;
        }
    }
}
