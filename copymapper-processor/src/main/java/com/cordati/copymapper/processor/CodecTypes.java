package com.cordati.copymapper.processor;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.CodeBlock;
import com.palantir.javapoet.TypeName;
import java.math.BigDecimal;
import com.cordati.copymapper.cobol.Sign;
import com.cordati.copymapper.processor.model.FieldModel;

/**
 * The types of the runtime API that a generated codec uses, and the code of the number
 * attributes of a field.
 */
final class CodecTypes {

    static final ClassName BOOK_CODEC = ClassName.get("com.cordati.copymapper.spi", "BookCodec");
    static final ClassName BOOK_WRITER = ClassName.get("com.cordati.copymapper.codec", "BookWriter");
    static final ClassName BOOK_READER = ClassName.get("com.cordati.copymapper.codec", "BookReader");
    static final ClassName FORMATS = ClassName.get("com.cordati.copymapper.codec", "Formats");
    static final ClassName EDITED_PICTURE = ClassName.get("com.cordati.copymapper.codec",
        "EditedPicture");
    static final ClassName EMPTY_SLOT = ClassName.get("com.cordati.copymapper.codec", "EmptySlot");
    static final ClassName CODEC_CONTEXT = ClassName.get("com.cordati.copymapper.convert",
        "CodecContext");
    static final ClassName FIELD_CONTEXT = ClassName.get("com.cordati.copymapper.convert",
        "FieldContext");
    static final ClassName USAGE = ClassName.get("com.cordati.copymapper.cobol", "Usage");
    static final ClassName MAPPING_EXCEPTION = ClassName.get("com.cordati.copymapper.exception",
        "MappingException");
    static final ClassName INVALID_VALUE_EXCEPTION = ClassName.get(
        "com.cordati.copymapper.exception", "InvalidValueException");
    static final ClassName GENERATED = ClassName.get("javax.annotation.processing",
        "Generated");
    static final ClassName DECIMAL = ClassName.get(BigDecimal.class);
    static final TypeName BYTES = TypeName.get(byte[].class);

    private CodecTypes() {
    }

    /**
     * Gives the arguments of a number. The sign comes only when it is not the default. Thus,
     * the codecs of the books without a {@code SIGN} clause do not change.
     */
    static CodeBlock numberAttributes(FieldModel field) {
        CodeBlock attributes = CodeBlock.of("$L, $L, $L, $T.$N", field.length(), field.scale(),
            field.signed(), USAGE, field.usage().name());
        return field.sign() == Sign.TRAILING ? attributes
            : CodeBlock.of("$L, $T.$N", attributes, Sign.class, field.sign().name());
    }
}
