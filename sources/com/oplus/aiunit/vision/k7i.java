package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PropertyCompatR.kt */
/* loaded from: classes10.dex */
public final class k7i extends Lambda implements Function2<String, String, String> {
    public static final k7i INSTANCE = new k7i();

    public k7i() {
        super(2);
    }

    public final String invoke(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "def");
        String f = fo7.f(str, str2);
        return f == null ? str2 : f;
    }
}
