package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaExpandUtils.kt */
/* loaded from: classes9.dex */
public final class gkc extends Lambda implements Function1<Object, Boolean> {
    public static final gkc INSTANCE = new gkc();

    public gkc() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(obj, Float.valueOf(0.0f)));
    }
}
