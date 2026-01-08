package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;

/* compiled from: AuthenticationManager.java */
/* loaded from: classes.dex */
public final class ge1 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4545a;

    public ge1(String str) {
        Intrinsics.checkNotNullParameter(str, "symbol");
        this.f4545a = str;
    }

    public final String toString() {
        return q15.a(new StringBuilder("<"), (String) this.f4545a, Typography.greater);
    }
}
