package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProgramShader.kt */
/* loaded from: classes12.dex */
public final class b6i {

    /* renamed from: a  reason: collision with root package name */
    public final q69 f2229a;
    public final q69 b;

    public b6i(q69 q69, q69 q692) {
        Intrinsics.checkNotNullParameter(q69, "vertexGlShader");
        Intrinsics.checkNotNullParameter(q692, "fragmentGlShader");
        this.f2229a = q69;
        this.b = q692;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b6i)) {
            return false;
        }
        b6i b6i = (b6i) obj;
        if (Intrinsics.areEqual(this.f2229a, b6i.f2229a) && Intrinsics.areEqual(this.b, b6i.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2229a.hashCode() * 31);
    }

    public final String toString() {
        return "ProgramShader(vertexGlShader=" + this.f2229a + ", fragmentGlShader=" + this.b + ')';
    }

    public b6i() {
        this(new q69(), new q69());
    }
}
