package com.google.auto.common;

import com.google.auto.common.GeneratedAnnotationSpecs;
import com.oplus.aiunit.vision.wv8;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import java.util.Optional;
import java.util.function.Function;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.Elements;

/* loaded from: classes5.dex */
public final class GeneratedAnnotationSpecs {
    private GeneratedAnnotationSpecs() {
    }

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<com.squareup.javapoet.AnnotationSpec> */
    @Deprecated
    public static Optional<AnnotationSpec> generatedAnnotationSpec(Elements elements, Class<?> cls) {
        return generatedAnnotationSpecBuilder(elements, cls).map(new wv8());
    }

    /* JADX DEBUG: Type inference failed for r1v2. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<com.squareup.javapoet.AnnotationSpec$Builder> */
    private static Optional<AnnotationSpec.Builder> generatedAnnotationSpecBuilder(Elements elements, Class<?> cls) {
        return GeneratedAnnotations.generatedAnnotation(elements).map(new Function(cls) { // from class: com.oplus.aiunit.vision.tv8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Class f10544a;

            {
                this.f10544a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return GeneratedAnnotationSpecs.d(this.f10544a, (TypeElement) obj);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AnnotationSpec lambda$generatedAnnotationSpec$0(String str, AnnotationSpec.Builder builder) {
        return builder.addMember("comments", "$S", new Object[]{str}).build();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AnnotationSpec lambda$generatedAnnotationSpec$1(String str, AnnotationSpec.Builder builder) {
        return builder.addMember("comments", "$S", new Object[]{str}).build();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AnnotationSpec.Builder lambda$generatedAnnotationSpecBuilder$2(Class cls, TypeElement typeElement) {
        return AnnotationSpec.builder(ClassName.get(typeElement)).addMember("value", "$S", new Object[]{cls.getCanonicalName()});
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AnnotationSpec.Builder lambda$generatedAnnotationSpecBuilder$3(Class cls, TypeElement typeElement) {
        return AnnotationSpec.builder(ClassName.get(typeElement)).addMember("value", "$S", new Object[]{cls.getCanonicalName()});
    }

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<com.squareup.javapoet.AnnotationSpec> */
    @Deprecated
    public static Optional<AnnotationSpec> generatedAnnotationSpec(Elements elements, Class<?> cls, String str) {
        return generatedAnnotationSpecBuilder(elements, cls).map(new Function(str) { // from class: com.oplus.aiunit.vision.uv8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f10992a;

            {
                this.f10992a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return GeneratedAnnotationSpecs.c(this.f10992a, (AnnotationSpec.Builder) obj);
            }
        });
    }

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<com.squareup.javapoet.AnnotationSpec$Builder> */
    private static Optional<AnnotationSpec.Builder> generatedAnnotationSpecBuilder(Elements elements, SourceVersion sourceVersion, Class<?> cls) {
        return GeneratedAnnotations.generatedAnnotation(elements, sourceVersion).map(new Function(cls) { // from class: com.oplus.aiunit.vision.vv8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Class f11429a;

            {
                this.f11429a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return GeneratedAnnotationSpecs.e(this.f11429a, (TypeElement) obj);
            }
        });
    }

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<com.squareup.javapoet.AnnotationSpec> */
    public static Optional<AnnotationSpec> generatedAnnotationSpec(Elements elements, SourceVersion sourceVersion, Class<?> cls) {
        return generatedAnnotationSpecBuilder(elements, sourceVersion, cls).map(new wv8());
    }

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<com.squareup.javapoet.AnnotationSpec> */
    public static Optional<AnnotationSpec> generatedAnnotationSpec(Elements elements, SourceVersion sourceVersion, Class<?> cls, String str) {
        return generatedAnnotationSpecBuilder(elements, sourceVersion, cls).map(new Function(str) { // from class: com.oplus.aiunit.vision.sv8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f10096a;

            {
                this.f10096a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return GeneratedAnnotationSpecs.a(this.f10096a, (AnnotationSpec.Builder) obj);
            }
        });
    }
}
