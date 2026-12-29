package com.cordati.copymapper.copybook.map;

import java.nio.charset.StandardCharsets;
import java.util.List;
import com.cordati.copymapper.copybook.diag.Diagnostic;
import com.cordati.copymapper.copybook.diag.Severity;
import com.cordati.copymapper.copybook.model.ClassModel;
import com.cordati.copymapper.copybook.model.MemberModel;
import com.cordati.copymapper.copybook.parse.CopybookParser;
import com.cordati.copymapper.copybook.parse.ParseOptions;
import com.cordati.copymapper.copybook.parse.ParseResult;
import com.cordati.copymapper.copybook.parse.SourceFormat;

/** Helpers for mapper tests: free-format copybook text to a map result. */
final class Mapping {

    private Mapping() {
    }

    static MapResult map(MappingOptions options, String... lines) {
        ParseResult parsed = CopybookParser.parse("ORDER.cpy", String.join("\n", lines),
            new ParseOptions(SourceFormat.FREE, StandardCharsets.UTF_8, List.of(), null));
        if (parsed.hasErrors()) {
            throw new AssertionError("parse errors: " + parsed.diagnostics());
        }
        return ModelMapper.map(parsed.copybook(), options);
    }

    static MapResult map(String... lines) {
        return map(MappingOptions.defaults(), lines);
    }

    /** Gives the diagnostics without the info diagnostics of the record lengths. */
    static List<Diagnostic> diagnostics(MapResult result) {
        return result.diagnostics().stream().filter(d -> d.severity() != Severity.INFO
            || !d.message().matches("record \\S+ has .*bytes")).toList();
    }

    static ClassModel type(MapResult result, String name) {
        return result.model().classes().stream().filter(c -> c.name().equals(name))
            .findFirst().orElseThrow(() -> new AssertionError("no class " + name + " in "
                + result.model().classes().stream().map(ClassModel::name).toList()));
    }

    static MemberModel member(ClassModel type, String name) {
        return type.members().stream().filter(m -> m.name().equals(name)).findFirst()
            .orElseThrow(() -> new AssertionError("no member " + name + " in "
                + type.members().stream().map(MemberModel::name).toList()));
    }
}
