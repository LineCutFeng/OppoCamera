package com.oplus.aiunit.vision;

import java.lang.annotation.Annotation;

/* compiled from: SkipCallbackExecutorImpl.java */
/* loaded from: classes3.dex */
public final class htk implements gtk {
    public static final htk b = new htk();

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return gtk.class;
    }

    @Override // java.lang.annotation.Annotation, java.lang.Object
    public final boolean equals(Object obj) {
        return obj instanceof gtk;
    }

    @Override // java.lang.annotation.Annotation, java.lang.Object
    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation, java.lang.Object
    public final String toString() {
        return "@" + gtk.class.getName() + "()";
    }
}
