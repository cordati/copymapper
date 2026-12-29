package com.cordati.copymapper.processor;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.testing.compile.Compilation;
import com.google.testing.compile.CompilationSubject;
import com.google.testing.compile.Compiler;
import java.util.List;
import java.util.ServiceLoader;
import javax.annotation.processing.Processor;
import org.junit.jupiter.api.Test;
import com.cordati.copymapper.annotation.Direction;
import com.cordati.copymapper.annotation.EmptyItem;
import com.cordati.copymapper.cobol.Sign;
import com.cordati.copymapper.cobol.Usage;
import com.cordati.copymapper.processor.model.CollectionModel;
import com.cordati.copymapper.processor.model.FieldModel;
import com.cordati.copymapper.processor.model.ItemModel;
import com.cordati.copymapper.processor.model.MemberModel;

class ModelTest {

    @Test
    void descriptorIdentifiesClassFieldAndOrder() {
        FieldModel count = new FieldModel("Order", "lineCount", 3, 3, Direction.OUTPUT,
            Usage.DISPLAY, 0, false, Sign.TRAILING, "yyyyMMdd", FieldModel.JavaKind.INT, null, "getLineCount",
            "setLineCount", null, 3, null, null);
        MemberModel lines = new CollectionModel("Order", "lines", 4, Direction.OUTPUT, count, 5,
            false, new ItemModel(null, List.of(), 0, null), "getLines", "setLines",
            EmptyItem.LOW_VALUES, null, 0, false);
        assertThat(count.descriptor()).isEqualTo("Order.lineCount (order 3)");
        assertThat(lines.descriptor()).isEqualTo("Order.lines (order 4)");
    }

    @Test
    void publicConstructorBuildsModels() {
        Compilation compilation = Compiler.javac().withProcessors(new CopyMapperProcessor())
            .compile(TestCompiler.source("Order", "@Operation public class Order { " + TestCompiler.ID_FIELD + " }"));
        CompilationSubject.assertThat(compilation).succeededWithoutWarnings();
    }

    @Test
    void serviceFileRegistersTheProcessor() {
        List<Class<?>> types = ServiceLoader.load(Processor.class).stream()
            .<Class<?>>map(ServiceLoader.Provider::type).toList();
        assertThat(types).contains(CopyMapperProcessor.class);
    }
}
