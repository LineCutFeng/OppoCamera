package com.google.auto.common;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.UnmodifiableIterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.AnnotationValueVisitor;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.SimpleAnnotationValueVisitor8;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class AnnotationOutput {
    private static final AnnotationValueVisitor<AnnotationValue, AnnotationValue> ARRAY_VISITOR = new SimpleAnnotationValueVisitor8<AnnotationValue, AnnotationValue>() { // from class: com.google.auto.common.AnnotationOutput.1
        public AnnotationValue defaultAction(Object obj, AnnotationValue annotationValue) {
            return annotationValue;
        }

        public /* bridge */ /* synthetic */ Object visitArray(List list, Object obj) {
            return visitArray((List<? extends AnnotationValue>) list, (AnnotationValue) obj);
        }

        public AnnotationValue visitArray(List<? extends AnnotationValue> list, AnnotationValue annotationValue) {
            return list.size() == 1 ? (AnnotationValue) Iterables.getOnlyElement(list) : annotationValue;
        }
    };

    /* loaded from: classes5.dex */
    public static class SourceFormVisitor extends SimpleAnnotationValueVisitor8<Void, StringBuilder> {
        private SourceFormVisitor() {
        }

        private String formatType(TypeMirror typeMirror) {
            return MoreTypes.asTypeElement(typeMirror).getQualifiedName().toString();
        }

        public /* bridge */ /* synthetic */ Object visitArray(List list, Object obj) {
            return visitArray((List<? extends AnnotationValue>) list, (StringBuilder) obj);
        }

        public Void defaultAction(Object obj, StringBuilder sb) {
            sb.append(obj);
            return null;
        }

        public Void visitAnnotation(AnnotationMirror annotationMirror, StringBuilder sb) {
            sb.append('@');
            sb.append(formatType(annotationMirror.getAnnotationType()));
            ImmutableMap copyOf = ImmutableMap.copyOf(annotationMirror.getElementValues());
            if (copyOf.isEmpty()) {
                return null;
            }
            sb.append('(');
            Optional shortForm = AnnotationOutput.shortForm(copyOf);
            if (shortForm.isPresent()) {
                visit(AnnotationOutput.maybeShorten((AnnotationValue) shortForm.get()), sb);
            } else {
                UnmodifiableIterator it = copyOf.entrySet().iterator();
                String str = "";
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    sb.append(str);
                    sb.append((CharSequence) ((ExecutableElement) entry.getKey()).getSimpleName());
                    sb.append(" = ");
                    visit(AnnotationOutput.maybeShorten((AnnotationValue) entry.getValue()), sb);
                    str = ", ";
                }
            }
            sb.append(')');
            return null;
        }

        public Void visitArray(List<? extends AnnotationValue> list, StringBuilder sb) {
            sb.append('{');
            String str = "";
            for (AnnotationValue annotationValue : list) {
                sb.append(str);
                visit(annotationValue, sb);
                str = ", ";
            }
            sb.append('}');
            return null;
        }

        public Void visitByte(byte b, StringBuilder sb) {
            sb.append("(byte) ");
            sb.append((int) b);
            return null;
        }

        public Void visitChar(char c, StringBuilder sb) {
            AnnotationOutput.appendQuoted(sb, c);
            return null;
        }

        public Void visitDouble(double d, StringBuilder sb) {
            if (Double.isNaN(d)) {
                sb.append("Double.NaN");
                return null;
            } else if (d == Double.POSITIVE_INFINITY) {
                sb.append("Double.POSITIVE_INFINITY");
                return null;
            } else if (d == Double.NEGATIVE_INFINITY) {
                sb.append("Double.NEGATIVE_INFINITY");
                return null;
            } else {
                sb.append(d);
                return null;
            }
        }

        public Void visitEnumConstant(VariableElement variableElement, StringBuilder sb) {
            sb.append(formatType(variableElement.asType()));
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            sb.append((CharSequence) variableElement.getSimpleName());
            return null;
        }

        public Void visitFloat(float f, StringBuilder sb) {
            if (Float.isNaN(f)) {
                sb.append("Float.NaN");
                return null;
            } else if (f == Float.POSITIVE_INFINITY) {
                sb.append("Float.POSITIVE_INFINITY");
                return null;
            } else if (f == Float.NEGATIVE_INFINITY) {
                sb.append("Float.NEGATIVE_INFINITY");
                return null;
            } else {
                sb.append(f);
                sb.append('F');
                return null;
            }
        }

        public Void visitLong(long j, StringBuilder sb) {
            sb.append(j);
            sb.append('L');
            return null;
        }

        public Void visitShort(short s, StringBuilder sb) {
            sb.append("(short) ");
            sb.append((int) s);
            return null;
        }

        public Void visitString(String str, StringBuilder sb) {
            AnnotationOutput.appendQuoted(sb, str);
            return null;
        }

        public Void visitType(TypeMirror typeMirror, StringBuilder sb) {
            sb.append(formatType(typeMirror));
            sb.append(".class");
            return null;
        }
    }

    private AnnotationOutput() {
    }

    private static void appendEscaped(StringBuilder sb, char c) {
        if (c == '\t') {
            sb.append("\\t");
        } else if (c == '\n') {
            sb.append("\\n");
        } else if (c == '\r') {
            sb.append("\\r");
        } else if (c == '\"' || c == '\'' || c == '\\') {
            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
            sb.append(c);
        } else if (c < ' ') {
            sb.append(String.format("\\%03o", Integer.valueOf(c)));
        } else if (c < 127 || Character.isLetter(c)) {
            sb.append(c);
        } else {
            sb.append(String.format("\\u%04x", Integer.valueOf(c)));
        }
    }

    /* access modifiers changed from: private */
    public static StringBuilder appendQuoted(StringBuilder sb, String str) {
        sb.append(Typography.quote);
        for (int i = 0; i < str.length(); i++) {
            appendEscaped(sb, str.charAt(i));
        }
        sb.append(Typography.quote);
        return sb;
    }

    /* access modifiers changed from: private */
    public static AnnotationValue maybeShorten(AnnotationValue annotationValue) {
        return (AnnotationValue) ARRAY_VISITOR.visit(annotationValue, annotationValue);
    }

    /* access modifiers changed from: private */
    public static Optional<AnnotationValue> shortForm(Map<ExecutableElement, AnnotationValue> map) {
        if (map.size() != 1 || !((ExecutableElement) Iterables.getOnlyElement(map.keySet())).getSimpleName().contentEquals("value")) {
            return Optional.empty();
        }
        return Optional.of((AnnotationValue) Iterables.getOnlyElement(map.values()));
    }

    public static String toString(AnnotationValue annotationValue) {
        StringBuilder sb = new StringBuilder();
        new SourceFormVisitor().visit(annotationValue, sb);
        return sb.toString();
    }

    public static String toString(AnnotationMirror annotationMirror) {
        StringBuilder sb = new StringBuilder();
        new SourceFormVisitor().visitAnnotation(annotationMirror, sb);
        return sb.toString();
    }

    /* access modifiers changed from: private */
    public static StringBuilder appendQuoted(StringBuilder sb, char c) {
        sb.append('\'');
        appendEscaped(sb, c);
        sb.append('\'');
        return sb;
    }
}
