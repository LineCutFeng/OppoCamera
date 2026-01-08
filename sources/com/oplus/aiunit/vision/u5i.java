package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Processor.kt */
/* loaded from: classes9.dex */
public abstract class u5i {

    /* renamed from: a  reason: collision with root package name */
    public final String f10653a;
    public final b4j b;

    public u5i(String str, b4j b4j) {
        Intrinsics.checkNotNullParameter(str, "businessName");
        this.f10653a = str;
        this.b = b4j;
    }

    public abstract String b();

    public final String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(b());
        sb.append('[');
        return q15.a(sb, this.f10653a, ']');
    }

    public abstract c5i d();

    public final String toString() {
        return c();
    }

    public void a() {
    }
}
