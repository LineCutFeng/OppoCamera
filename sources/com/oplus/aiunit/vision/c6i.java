package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProgramShader.kt */
/* loaded from: classes9.dex */
public final class c6i {

    /* renamed from: a  reason: collision with root package name */
    public final r69 f2660a;
    public final r69 b;

    public c6i() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6i)) {
            return false;
        }
        c6i c6i = (c6i) obj;
        if (Intrinsics.areEqual(this.f2660a, c6i.f2660a) && Intrinsics.areEqual(this.b, c6i.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2660a.hashCode() * 31);
    }

    public final String toString() {
        return "ProgramShader(vertexGlShader=" + this.f2660a + ", fragmentGlShader=" + this.b + ')';
    }

    public c6i(r69 r69, r69 r692) {
        Intrinsics.checkNotNullParameter(r69, "vertexGlShader");
        Intrinsics.checkNotNullParameter(r692, "fragmentGlShader");
        this.f2660a = r69;
        this.b = r692;
    }

    public /* synthetic */ c6i(int i) {
        this(new r69(), new r69());
    }
}
