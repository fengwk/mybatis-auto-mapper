package fun.fengwk.automapper.processor;

import com.google.testing.compile.Compilation;
import com.google.testing.compile.Compiler;
import com.google.testing.compile.JavaFileObjects;
import org.junit.Test;

import javax.tools.JavaFileObject;
import javax.tools.StandardLocation;
import java.io.IOException;
import java.util.Optional;

import static com.google.testing.compile.CompilationSubject.assertThat;

/**
 * @author fengwk
 */
public class AutoMapperProcessorTest {

    @Test
    public void testDemo() throws IOException {
        Compilation compilation = Compiler
                .javac()
                .withProcessors(new AutoMapperProcessor())
                .compile(
                        JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoDO.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoMapper.java")
                );
        Optional<JavaFileObject> generatedFile = compilation.generatedFile(
            StandardLocation.CLASS_OUTPUT,
            "fun/fengwk/automapper/processor/demo/DemoMapper.xml"
        );
        assert generatedFile.isPresent();

        String xml = generatedFile.get().getCharContent(false).toString();
        assert xml.contains("from `demo`");
        assert xml.contains("limit #{limit}");
    }

    @Test
    public void testUser() {
        Compilation compilation = Compiler
            .javac()
            .withProcessors(new AutoMapperProcessor())
            .compile(
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/user/CacheRepository.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/user/GsonCacheRepository.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/user/SimpleIdCacheRepository.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/user/GsonLongIdCacheRepository.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/user/UserDO.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/user/UserMapper.java")
            );
        assertThat(compilation).generatedFile(StandardLocation.CLASS_OUTPUT, "fun/fengwk/automapper/processor/user/UserMapper.xml");
    }

    @Test
    public void testExample() throws IOException {
        Compilation compilation = Compiler
                .javac()
                .withProcessors(new AutoMapperProcessor())
                .compile(
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/mapper/BaseMapper.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/mapper/EmptyMapper.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/mapper/ExampleMapper.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/mapper/SimpleExampleMapper.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/model/BaseDO.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/model/EmptyDO.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/model/ExampleDO.java"),
                        JavaFileObjects.forResource("fun/fengwk/automapper/example/model/SimpleExampleDO.java")
                );

        Optional<JavaFileObject> generatedFile = compilation.generatedFile(
            StandardLocation.CLASS_OUTPUT,
            "fun/fengwk/automapper/example/mapper/ExampleMapper.xml"
        );
        assert generatedFile.isPresent();

        String xml = generatedFile.get().getCharContent(false).toString();
        assert xml.contains("<insert id=\"insertSelective\"");
        assert xml.contains("<if test=\"name != null\">`name`,</if>");
        assert xml.contains("<if test=\"name != null\">#{name},</if>");
        assert !xml.contains("<if test=\"sort != null\">`sort`,</if>");
    }

    @Test
    public void testDemoPostgreSql() throws IOException {
        Compilation compilation = Compiler
            .javac()
            .withProcessors(new AutoMapperProcessor())
            .compile(
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/BaseMapper.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/BaseDO.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoDO.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoPgMapper.java")
            );

        Optional<JavaFileObject> generatedFile = compilation.generatedFile(
            StandardLocation.CLASS_OUTPUT,
            "fun/fengwk/automapper/processor/demo/DemoPgMapper.xml"
        );
        assert generatedFile.isPresent();

        String xml = generatedFile.get().getCharContent(false).toString();
        assert xml.contains("from \"demo_pg\"");
        assert xml.contains("like #{name} || '%'");
        assert xml.contains("limit #{limit} offset #{offset}");
        assert xml.contains("<foreach collection=\"collection\" item=\"item\" separator=\",\">");
        assert xml.contains("<otherwise>default</otherwise>");
    }

    @Test
    public void testDemoSql92() throws IOException {
        Compilation compilation = Compiler
            .javac()
            .withProcessors(new AutoMapperProcessor())
            .compile(
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/BaseMapper.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/BaseDO.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoDO.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoSql92Mapper.java")
            );

        Optional<JavaFileObject> generatedFile = compilation.generatedFile(
            StandardLocation.CLASS_OUTPUT,
            "fun/fengwk/automapper/processor/demo/DemoSql92Mapper.xml"
        );
        assert generatedFile.isPresent();

        String xml = generatedFile.get().getCharContent(false).toString();
        assert xml.contains("from \"demo_sql92\"");
        assert xml.contains("limit #{limit} offset #{offset}");
        assert xml.contains("like '${name}%'");
    }

    @Test
    public void testDemoSqlite() throws IOException {
        Compilation compilation = Compiler
            .javac()
            .withProcessors(new AutoMapperProcessor())
            .compile(
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/BaseMapper.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/BaseDO.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoDO.java"),
                JavaFileObjects.forResource("fun/fengwk/automapper/processor/demo/DemoSqliteMapper.java")
            );

        Optional<JavaFileObject> generatedFile = compilation.generatedFile(
            StandardLocation.CLASS_OUTPUT,
            "fun/fengwk/automapper/processor/demo/DemoSqliteMapper.xml"
        );
        assert generatedFile.isPresent();

        String xml = generatedFile.get().getCharContent(false).toString();
        assert xml.contains("from \"demo_sqlite\"");
        assert xml.contains("like #{name} || '%'");
        assert xml.contains("limit #{limit} offset #{offset}");
        assert xml.contains("<foreach collection=\"collection\" item=\"item\" separator=\",\">");
        assert xml.contains("<otherwise>default</otherwise>");
    }

    @Test
    public void testOrderByFieldNameAllDialects() throws IOException {
        String[] mapperResources = {
            "fun/fengwk/automapper/processor/orderby/OrderByMySqlMapper.java",
            "fun/fengwk/automapper/processor/orderby/OrderByPgMapper.java",
            "fun/fengwk/automapper/processor/orderby/OrderBySql92Mapper.java",
            "fun/fengwk/automapper/processor/orderby/OrderBySqliteMapper.java"
        };
        for (String mapperResource : mapperResources) {
            String xmlResource = mapperResource.replace(".java", ".xml");

            Compilation compilation = Compiler
                .javac()
                .withProcessors(new AutoMapperProcessor())
                .compile(
                    JavaFileObjects.forResource("fun/fengwk/automapper/processor/orderby/OrderByDemoDO.java"),
                    JavaFileObjects.forResource(mapperResource)
                );

            Optional<JavaFileObject> generatedFile = compilation.generatedFile(
                StandardLocation.CLASS_OUTPUT, xmlResource
            );
            assert generatedFile.isPresent() : xmlResource;

            String xml = generatedFile.get().getCharContent(false).toString();
            // createTime 属性通过 @FieldName("gmt_create") 映射到数据库字段 gmt_create（@FieldName 指定的名字不加quote）
            assert xml.contains("<select id=\"findAllOrderByCreateTime\" resultType=\"fun.fengwk.automapper.processor.orderby.OrderByDemoDO\">") : xmlResource;
            assert xml.contains("order by gmt_create") : xmlResource;
            assert !xml.contains("order by create_time") : xmlResource;
            // 多字段排序：其余字段名经过naming converter转换并quote
            String quote = xml.contains("`") ? "`" : "\"";
            assert xml.contains("order by gmt_create, " + quote + "id" + quote + " desc") : xmlResource;
            // 非JavaBean属性的OrderBy变量保持naming converter fallback
            assert xml.contains("order by " + quote + "some_field" + quote) : xmlResource;
            // MethodExpr 与方法名表达式使用相同的解析规则
            assert xml.contains("<select id=\"listByCreateTime\" resultType=\"fun.fengwk.automapper.processor.orderby.OrderByDemoDO\">") : xmlResource;
        }
    }

}
